package Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import Variantes.PabloBase;
import Variantes.YagoBase;
import Variantes.YagoDemonio;
import Variantes.YagoTonto;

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
		// Sólo hay que rellenar aqui según se crean pulleables para poder sacarlos.
		pool.add(new PabloBase());
		pool.add(new YagoBase());
		pool.add(new YagoDemonio(0)); // al querer usar variantes hay que volver a setear el punteroSlot
		pool.add(new YagoTonto(0));

		// Se meten más o menos según la raridad
		for (int i = 0; i < pool.size(); i++) {
			switch (pool.get(i).getRarity()) {
				case Rarity.COMMON:
					for (int j = 0; j < GeneralManager.COMMON_CHANCE * 10; j++) {
						stadisticPool.add(pool.get(i));
					}
				case Rarity.RARE:
					for (int j = 0; j < GeneralManager.RARE_CHANCE * 10; j++) {
						stadisticPool.add(pool.get(i));
					}
				case Rarity.EPIC:
					for (int j = 0; j < GeneralManager.EPIC_CHANCE * 10; j++) {
						stadisticPool.add(pool.get(i));
					}
				case Rarity.LEGENDARY:
					for (int j = 0; j < GeneralManager.LEGENDARY_CHANCE * 10; j++) {
						stadisticPool.add(pool.get(i));
					}
				default:
					break;
			}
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
