package Variantes;

import java.util.Arrays;

import Elements.Skill;
import Elements.Variants;
import Utils.Pulleable;
import Utils.Rarity;

public class YagoTonto extends Variants implements Pulleable {

	public YagoTonto() {
		this(0);
	}

	public YagoTonto(int punteroSlot) {
		super("Yago Tonto", punteroSlot);
		this.todas[0] = Arrays.asList(new Skill("Opcion 1"), new Skill("Opcion 2"));
		this.todas[1] = Arrays.asList(new Skill("Opcion 3"), new Skill("Opcion 4"));
		this.todas[2] = Arrays.asList(new Skill("Opcion 5"), new Skill("Opcion 6"));
		this.todas[3] = Arrays.asList(new Skill("Opcion 5"), new Skill("Opcion 6"));
		this.todas[4] = Arrays.asList(new Skill("Opcion 5"), new Skill("Opcion 6"));

		// asíi hasta 12
		fillSkillSelector(punteroSlot); // esto va a rellenar las posibles skills a desbloquear a partir del
		// slotdeInicio
		System.out.println(skillSelector.getFirst().showOptions());
	}

	@Override
	public void setRarity() {
		this.rarity = Rarity.COMMON;
	}

}
