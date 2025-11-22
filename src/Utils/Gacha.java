package Utils;

import java.util.ArrayList;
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
        loadPulleables(); // Si no funciona, pongo a mano los que quiera y fuera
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

    private static void loadPulleables() {
        try {
            String packageName = "Variantes";
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            String path = packageName.replace('.', '/');
            java.net.URL resource = classLoader.getResource(path);
            if (resource == null) {
                System.err.println("No se encontró el paquete: " + packageName);
                return;
            }
            java.io.File directory = null;
            try {
                directory = new java.io.File(resource.toURI());
            } catch (java.net.URISyntaxException e) {
                directory = new java.io.File(resource.getPath());
            }

            if (directory.exists()) {
                String[] files = directory.list();
                if (files != null) {
                    for (String file : files) {
                        if (file.endsWith(".class")) {
                            String className = packageName + "." + file.substring(0, file.length() - 6);
                            try {
                                Class<?> clazz = Class.forName(className);
                                // Se supone que siempre van a ser clases, pero por si acaso:
                                if (Pulleable.class.isAssignableFrom(clazz) && !clazz.isInterface()
                                        && !java.lang.reflect.Modifier.isAbstract(clazz.getModifiers())) {
                                    pool.add((Pulleable) clazz.getDeclaredConstructor().newInstance());
                                }
                            } catch (ClassNotFoundException e) {
                                System.err.println("Clase no encontrada: " + className);
                            } catch (NoSuchMethodException e) {
                                System.err.println("La clase " + className
                                        + " necesita un constructor vacío para ser cargada dinámicamente.");
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Pulleable basicPull() {
        return stadisticPool.get(random.nextInt(stadisticPool.size()));
    }

    public static List<Pulleable> multiPull(int pulls) {
        List<Pulleable> result = new ArrayList<>();
        for (int i = 0; i < pulls; i++) {
            result.add(basicPull());
        }
        return result;
    }

}
