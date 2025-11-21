package GUI;

import java.util.ArrayList;
import Elements.TeamMember;
import Elements.Variants;

import java.util.List;

public class User {

	private ArrayList<TeamMember> colection = new ArrayList<>(); // almaceno TeamMembers, los cuales poseen versiones
																	// como
																	// ampliaciones.
	private ArrayList<TeamMember> team = new ArrayList<>();
	private int ageStones;
	private List<Variants> variantsStorage = new ArrayList<>();

	public ArrayList<TeamMember> getColection() {
		return colection;
	}

	public void setColection(ArrayList<TeamMember> colection) {
		this.colection = colection;
	}

	public ArrayList<TeamMember> getTeam() {
		return team;
	}

	public void setTeam(ArrayList<TeamMember> team) {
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
