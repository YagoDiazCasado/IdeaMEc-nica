package Elements;

import java.util.ArrayList;

public class TeamMember {

	private ArrayList<BaseCharacter> copies = new ArrayList(); // numero de copias del personaje base.

	private BaseCharacter currentBuildInUse; // aquí se guarda el personaje base de la lista que se esté usando
	// Así, se pueden mostrar todas las builds que se tienen y usar una cuando se
	// llama a este Team Member:

	public ArrayList<BaseCharacter> getCopies() {
		return copies;
	}

	@Override
	public String toString() {
		return "[" + this.currentBuildInUse + "]";
	}

	public void setCopies(ArrayList<BaseCharacter> copies) {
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
