package Elements;

import java.util.List;

import Cards.Card;

public class cardSelector {
	public List<Card> skillsAElegir;

	public cardSelector(List<Card> skillsAElegir) {
		this.skillsAElegir = skillsAElegir;
	}

	public List<Card> getOptions() {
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
