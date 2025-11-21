package Elements;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import Utils.Pulleable;

public abstract class Variants implements Pulleable {
	protected String versionName; // Ej: "Demonio", "Ascendido"
	protected List<Skill> skillTree = new ArrayList<Skill>(); // Las habilidades desbloqueadas en esta variante
	protected List<SkillSelector> skillSelector = new ArrayList<SkillSelector>(); // tiene 12 huecos fijos.
	protected int slotInicio;

	public Variants(String name, int punteroSlot) {
		this.versionName = name;
		this.slotInicio = punteroSlot; // desbloqueará habilidades según el slot que toque rellenar

	}

	public void fillSkillSelector(int punteroSlot) {
		for (int i = punteroSlot; i < 12; i++) {
			try {
				SkillSelector s = new SkillSelector(overrideThisFill(i)); // esto va a crear en el selector varias
																			// opciones
																			// de skill por cada slot, por eso se le
																			// pasa de
																			// parámetro una lista
				skillSelector.add(s);
			} catch (Exception e) {
				skillSelector.add(new SkillSelector(Arrays.asList(new Skill("hueco perdido"))));
			}

		}
	}

	public List<Skill> overrideThisFill(int i) {
		System.out.println("HEcho");
		return skillTree;

	} // que cada subclase meta la skill i correspondient

	public Skill getSkillForSlot(int index) {
		if (index < skillTree.size()) {
			return skillTree.get(index);
		}
		return null;
	}

	public void unlockSkill(int opcion) { // el skill Selector mostrará opciones numeradas para ese nivel
		this.skillTree.add(skillSelector.get(slotInicio).getOptions().get(opcion));
		this.slotInicio++;
	}

	@Override
	public String toString() {
		return versionName;
	}

	public String getVersionName() {
		return versionName;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public List<Skill> getSkillTree() {
		return skillTree;
	}

	public void setSkillTree(ArrayList<Skill> skillTree) {
		this.skillTree = skillTree;
	}

	public List<SkillSelector> getSkillSelector() {
		return skillSelector;
	}

	public void setSkillSelector(List<SkillSelector> skillSelector) {
		this.skillSelector = skillSelector;
	}

	public int getSlotInicio() {
		return slotInicio;
	}

	public void setSlotInicio(int slotInicio) {
		this.slotInicio = slotInicio;
	}

	public void overrideThisFill() {
		// TODO Auto-generated method stub

	}

}