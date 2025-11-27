package Variantes;

import Elements.BaseCharacter;
import Utils.Pulleable;
import Utils.Rarity;
import Utils.SoulType;

import java.util.Random;

public class PabloBase extends BaseCharacter implements Pulleable {

    public PabloBase() {
        super("PabloBase");
        Random r = new Random();
        stats.put("vida", r.nextInt(30) + 1);
        stats.put("ataque", r.nextInt(30) + 1);
        stats.put("defensa", r.nextInt(30) + 1);
        stats.put("velocidad", r.nextInt(30) + 1);
        stats.put("precision", r.nextInt(30) + 1);
        stats.put("evasión", r.nextInt(30) + 1);
        stats.put("critico", r.nextInt(30) + 1);
        stats.put("critico_dano", r.nextInt(30) + 1);
        stats.put("vida_maxima", r.nextInt(30) + 1);
        stats.put("ataque_maximo", r.nextInt(30) + 1);
        stats.put("defensa_maxima", r.nextInt(30) + 1);
        stats.put("velocidad_maxima", r.nextInt(30) + 1);
        stats.put("precision_maxima", r.nextInt(30) + 1);
        stats.put("evasión_maxima", r.nextInt(30) + 1);
        stats.put("critico_maxima", r.nextInt(30) + 1);
        stats.put("critico_dano_maxima", r.nextInt(30) + 1);
    }

    @Override
    public void setRarity() {
        this.rarity = Rarity.COMMON;
    }

}
