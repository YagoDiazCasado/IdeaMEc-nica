package Elements;

//Esto hay que hacer que parezca más una Skill, poner más detalle como uso de stats, o incluso pensar en como hacer para que se usen con un run() o algo así, para que funcionen sólas

public class Skill {
	private String name;
	private int id;
	private String description;

	public Skill(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}
}