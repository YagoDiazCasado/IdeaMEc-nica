package Elements;

import java.util.ArrayList;
import java.util.List;

public class User {

	private List<TeamMember> colection = new ArrayList<TeamMember>(); // almaceno a todos los personajes
	private List<TeamMember> team = new ArrayList<TeamMember>(); // almaceno al equipo actual
	private List<Variants> variantsStorage = new ArrayList<Variants>();
	private int ageStones; // Lo que se usa para subir de nivel
	private String name;

	public User(String name) {
		this.name = name;
		this.ageStones = 1000;
		// Esto va a cargar todos los personajes Base con versiones Base de serie
		// Si no funciona los metemos a mano
		loadTeamMembers();
		// Luego sabemos que se puede cargar cualquier build nueva añadiendo una nueva
		// versión base al team member y poníendola o no de current build
	}

	public String getName() {
		return name;
	}

	// El User debe de ser el que gestiones poner variants en cada BaseCharacter,
	// porque sino no podemos quitar la variante de la lista de variants

	public java.util.Map<String, Integer> getStackedUnusedVariants() {
		java.util.Map<String, Integer> stackedVariants = new java.util.HashMap<>();
		for (Variants variant : variantsStorage) {
			stackedVariants.put(variant.getVersionName(),
					stackedVariants.getOrDefault(variant.getVersionName(), 0) + 1);
		}
		return stackedVariants;
	}

	public boolean applyVariantToTeamMember(TeamMember member, Variants variantToApply) {
		if (variantsStorage.remove(variantToApply)) {
			member.addVariants(variantToApply, this);
			return true;
		}
		return false;
	}

	public boolean levelUpTeamMember(TeamMember member, int cost) {
		if (this.ageStones >= cost) {
			this.ageStones -= cost;
			member.levelUp(); // Assuming TeamMember has a levelUp method
			return true;
		}
		return false;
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

	private void loadTeamMembers() {
		java.util.List<TeamMember> members = Utils.ReflectionUtils.getInstancesFromPackage("TeamMembers",
				TeamMember.class);
		for (TeamMember member : members) {
			colection.add(member);
			team.add(member);
		}
	}

}
