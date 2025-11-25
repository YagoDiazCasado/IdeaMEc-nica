package Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

//Tiene que ser el que pida piedras para tirar y el que escupa lotes de variants o BaseCharacters, ambos tienen la interfaz
//pulleable para poder salir de las mismas cajas/banners.
//Encargarse de las probabilidades bajas de que salgan baseCharacters, y poner en el GeneralManager
//Los baremos de estadísticas para que salgan raro, epico, legendario, y esa pesca.
//Además, añadirlo a la interfaz pulleable para que todos los que la tengan tengan que implementarlo

public class Gacha {

    private static Random random = new Random();
    private static List<Pulleable> pool = new ArrayList<>();
    private static List<Pulleable> stadisticPool = new ArrayList<>();

    static {
        pool = ReflectionUtils.getInstancesFromPackage("Variantes", Pulleable.class);
        pool.addAll(ReflectionUtils.getInstancesFromPackage("BaseCharacters", Pulleable.class));
        // Se meten más o menos según la rareza
        for (int i = 0; i < pool.size(); i++) {
            if (pool.get(i).getRarity() == null) {
                pool.get(i).setRarity(); // Asegurarse de que la rareza esté establecida
            }
            switch (pool.get(i).getRarity()) {
                case COMMON:
                    for (int j = 0; j < GeneralManager.COMMON_CHANCE * 10; j++) {
                        stadisticPool.add(pool.get(i));
                    }
                    break;
                case RARE:
                    for (int j = 0; j < GeneralManager.RARE_CHANCE * 10; j++) {
                        stadisticPool.add(pool.get(i));
                    }
                    break;
                case EPIC:
                    for (int j = 0; j < GeneralManager.EPIC_CHANCE * 10; j++) {
                        stadisticPool.add(pool.get(i));
                    }
                    break;
                case LEGENDARY:
                    for (int j = 0; j < GeneralManager.LEGENDARY_CHANCE * 10; j++) {
                        stadisticPool.add(pool.get(i));
                    }
                    break;
                default:
                    break;
            }
        }
    }

    public static Pulleable basicPull() {
        Pulleable template = stadisticPool.get(random.nextInt(stadisticPool.size()));
        try {
            // Devolvemos una NUEVA instancia para evitar que todos los jugadores compartan
            // el mismo objeto
            return template.getClass().getDeclaredConstructor().newInstance(); // una vez se apredne una palabra se
                                                                               // smpamea xd
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<Pulleable> multiPull(int pulls) {
        List<Pulleable> result = new ArrayList<>();
        for (int i = 0; i < pulls; i++) {
            result.add(basicPull());
        }
        return result;
    }

}
