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

	public String toString() {
		return this.name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Skill skill = (Skill) o;
		return id == skill.id;
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(id);
	}

}