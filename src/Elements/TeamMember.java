package Elements;

import java.util.ArrayList;
import java.util.List;

import Skills.Skill;

//Es lo que se usa en vez de directamente BaseCharacter, asique sirve de capa intermedia. Debe de servir de intermediario con sus metodos entre BaseCharacter y el usuario
public abstract class TeamMember { // también se debe heredar para usarse, todo por la simplicidad de
									// actualización.

	private List<BaseCharacter> copies = new ArrayList<>(); // numero de copias del personaje base.
	private String name; // siempre se lllama nombre asecas. Sirve de ID porque no hay 2 personajes
							// iguales, pero si build, por eso esas tienen UUID, igual que las variantes,
							// que se pueden llamar igual pero tener distintos niveles
	private BaseCharacter currentBuildInUse; // aquí se guarda el personaje base de la lista que se esté usando
	// Así, se pueden mostrar todas las builds que se tienen y usar una cuando se
	// llama a este Team Member

	public TeamMember(BaseCharacter b) { // Porque siempre tiene mínimo la build base
		this.name = b.getName();
		this.currentBuildInUse = b;
		this.copies.add(b);
	}

	public String getName() {
		return name;
	}

	public String showStats() {
		return this.currentBuildInUse.showStats();
	}

	public void unlockSkill(Skill seleccionada) {
		this.currentBuildInUse.unlockSkill(seleccionada);
	}

	public String showNextLevelUp() {
		return this.currentBuildInUse.showNextLevelUp();
	}

	public String showSkills() {
		return this.currentBuildInUse.showSkills();
	}

	public String showVariants() {
		return this.currentBuildInUse.showVariants();
	}

	public void levelUp() {
		this.currentBuildInUse.levelUp();
	}

	public void addVariants(Variants v, User s) {
		this.currentBuildInUse.addVariants(v, s);
	}

	public void showAllBuilds() { // para poder ver a que build cambiar
		for (int i = 0; i < copies.size(); i++) {
			System.out.println(i + " : " + copies.get(i).toString());
		}
	}

	public void switchBuild(int i) { // para cambiar a otra build
		this.currentBuildInUse = copies.get(i);
	}

	public BaseCharacter getBaseCharacter(int i) { // para modificarlos sin aplicarlos a uso
		return copies.get(i);
	}

	public List<BaseCharacter> getCopies() {
		return copies;
	}

	public void addCopy(BaseCharacter b) { // para añadir una build
		this.copies.add(b);
	}

	public void removeCopy(int i) { // para eliminar una build
	}

	@Override
	public String toString() {
		return "[" + this.name + "]";
	}

	public void setCopies(List<BaseCharacter> copies) {
		this.copies = copies;
	}

	public BaseCharacter getCurrentBuildInUse() {
		return currentBuildInUse;
	}

	public BaseCharacter getTeamMember() {
		return currentBuildInUse;
	}

	public void setCurrentBuildInUse(BaseCharacter currentBuildInUse) {
		this.currentBuildInUse = currentBuildInUse;
	}

}
