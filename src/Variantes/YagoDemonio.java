package Variantes;

import java.util.List;

import Elements.Skill;
import Elements.Variants;

public class YagoDemonio extends Variants {

	public YagoDemonio(int punteroSlot) {
		super("Yago Demonio", punteroSlot);
	}

	@Override
	public List<Skill> overrideThisFill(int i) {
		return null; // Aqui pongo la lista de habilidades
	}

}
