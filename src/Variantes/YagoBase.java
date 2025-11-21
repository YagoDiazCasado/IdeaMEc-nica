package Variantes;

import Elements.BaseCharacter;

public class YagoBase extends BaseCharacter {

	public YagoBase() {
		super("YagoBase");
		stats.put("vida", 10);
		stats.put("ataque", 3);
		stats.put("defensa", 10);
		stats.put("velocidad", 5);
		stats.put("precision", 10);
		stats.put("evasión", 11);
		stats.put("critico", 10);
		stats.put("critico_dano", 22);
		stats.put("vida_maxima", 4);
		stats.put("ataque_maximo", 10);
		stats.put("defensa_maxima", 10);
		stats.put("velocidad_maxima", 8);
		stats.put("precision_maxima", 10);
		stats.put("evasión_maxima", 11);
		stats.put("critico_maxima", 10);
		stats.put("critico_dano_maxima", 22);
	}

}
