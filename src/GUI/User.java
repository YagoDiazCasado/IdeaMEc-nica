package GUI;

import java.util.ArrayList;

import Elements.TeamMember;

public class User {

	private ArrayList<TeamMember> colection = new ArrayList(); // almaceno TeamMembers, los cuales poseen versiones como
																// ampliaciones.
	private ArrayList<TeamMember> team = new ArrayList();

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

}
