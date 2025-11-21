package Elements;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import Utils.Pulleable;

public abstract class BaseCharacter implements Pulleable { // a esta clase la creas con una versión Base haciendo
															// herencia y le puedes
	// añadir variantes. Mirar Variants para entender

	private String name;
	private int level;

	// Estaría bien cambiar esto por una pila
	private Stack<Variants> appliedVersions = new Stack<Variants>();

	public BaseCharacter(String n) {
		this.name = n;
		this.level = 0;
	}

	@Override
	public String toString() {
		return "BaseCharacter [name=" + name + "]";
	}

	public void addVariants(Variants v) {
		appliedVersions.push(v);
	}

	public void unlockSkill(Skill seleccionada) { // piden las opciones de este nivel accediendo a la variante
		int slotInicio = appliedVersions.size() - 1;
		appliedVersions.peek().unlockSkill(slotInicio);
		levelUp();
	}

	public String showNextLevelUp() {
		return appliedVersions.peek().getSkillSelector().get(this.level).showOptions(); // aqui tiene que ir el
																						// nivel, no el slot
																						// de
																						// la variante
		// Desde fuera hay que pedir el getOptions para poder pillarla
	}

	public String showSkills() {
		StringBuilder s = new StringBuilder();
		for (int i = 0; i < appliedVersions.size(); i++) {
			Variants v = appliedVersions.get(i);
			s.append("-----------------------------De la variante " + v.getVersionName()
					+ "------------------------------------\n");
			for (int j = 0; j < v.getSkillTree().size(); j++) {
				s.append("Nivel " + (i + j + 1) + " = " + v.getSkillForSlot(j).getName() + "\n");
			}
		}
		return s.toString();
	}

	public String showVariants() {
		return appliedVersions.toString();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Variants> getAppliedVersions() {
		return appliedVersions;
	}

	public void setAppliedVersions(Stack<Variants> appliedVersions) {
		this.appliedVersions = appliedVersions;
	}

	public int getLevel() {
		return level;
	}

	public void levelUp() {
		this.level++;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	// según está ahora sólo cambian habilidades posibles. Las stats ni existen.

}
