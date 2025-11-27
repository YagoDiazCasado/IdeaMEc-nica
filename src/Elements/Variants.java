package Elements;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import Skills.Skill;
import Skills.SkillVOid;
import Utils.GeneralManager;
import Utils.Rarity;

//Noramas para que funcione: 
//Las clases que la hereden deben de compeltar las 12 habiliades o habrá problemas

public abstract class Variants {

	private int maxSkills = GeneralManager.MAX_SKILLS;

	protected String versionName; // Ej: "Demonio", "Ascendido"
	protected List<Skill> skillTree = new ArrayList<Skill>(); // Las habilidades desbloqueadas en esta variante
	protected List<SkillSelector> skillSelector = new ArrayList<SkillSelector>(); // tiene 12 huecos fijos.
	protected int slotInicio;
	protected List<Skill>[] todas = new List[maxSkills];
	protected UUID id;
	protected Rarity rarity;
	protected Class<?> teamMember; // Con esto es más facil clasificar que variante es de cada personaje

	public Variants(String name, int punteroSlot, Class<?> teamMember) {
		this.teamMember = teamMember;
		this.versionName = name;
		this.slotInicio += punteroSlot; // desbloqueará habilidades según el slot que toque rellenar
		this.id = UUID.randomUUID();
	}

	public void fillSkillSelector(int punteroSlot) {
		for (int i = punteroSlot; i < maxSkills; i++) {
			try {
				SkillSelector s = new SkillSelector(todas[i]); // esto va a crear en el selector varias
																// opciones de skill por cada slot, por eso se le
																// pasa de parámetro una lista
				skillSelector.add(s);
			} catch (Exception e) {
				skillSelector.add(new SkillSelector(Arrays.asList(new SkillVOid())));
			}

		}
	}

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

	public Rarity getRarity() {
		return rarity;
	}

	public void setRarity(Rarity rarity) {
		this.rarity = rarity;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	public Class<?> getTeamMember() {
		return teamMember;
	}

	public void setTeamMember(Class<?> teamMember) {
		this.teamMember = teamMember;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Variants other = (Variants) obj;
		return id.equals(other.id);
	}

}