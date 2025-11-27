package Elements;

import java.util.List;

import Skills.Skill;

public class SkillSelector {
	public List<Skill> skillsAElegir;

	public SkillSelector(List<Skill> skillsAElegir) {
		this.skillsAElegir = skillsAElegir;
	}

	public List<Skill> getOptions() {
		return this.skillsAElegir;
	}

	public String showOptions() {
		StringBuilder cadena = new StringBuilder();
		for (int i = 0; i < skillsAElegir.size(); i++) {
			cadena.append(skillsAElegir.get(i).getName() + " : es la opcion " + i + "\n");
		}
		return cadena.toString();
	}

}
