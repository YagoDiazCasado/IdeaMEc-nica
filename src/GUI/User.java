package GUI;

import java.util.ArrayList;
import java.util.List;

import Elements.TeamMember;
import Elements.Variants;
import Variantes.PabloBase;
import Variantes.YagoBase;
import Variantes.Yago;
import Variantes.Pablo;

public class User {

	private List<TeamMember> colection = new ArrayList<TeamMember>(); // almaceno a todos los personajes
	private List<TeamMember> team = new ArrayList<TeamMember>(); // almaceno al equipo actual
	private List<Variants> variantsStorage = new ArrayList<Variants>();
	private int ageStones; // Lo que se usa para subir de nivel
	private String name;

	public User(String name) {
		this.name = name;
		this.ageStones = 0;
		TeamMember yago = new Yago(new YagoBase());
		team.add(yago);
		colection.add(yago);
		TeamMember pablo = new Pablo(new PabloBase());
		team.add(pablo);
		colection.add(pablo);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<TeamMember> getColection() {
		return colection;
	}

	public void setColection(List<TeamMember> colection) {
		this.colection = colection;
	}

	public List<TeamMember> getTeam() {
		return team;
	}

	public void setTeam(List<TeamMember> team) {
		this.team = team;
	}

	public int getAgeStones() {
		return ageStones;
	}

	public void setAgeStones(int ageStones) {
		this.ageStones = ageStones;
	}

	public List<Variants> getVariantsStorage() {
		return variantsStorage;
	}

	public void setVariantsStorage(List<Variants> variantsStorage) {
		this.variantsStorage = variantsStorage;
	}

}
