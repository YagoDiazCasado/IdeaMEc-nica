package Elements;

import java.util.UUID;

//Esto hay que hacer que parezca más una Skill, poner más detalle como uso de stats, o incluso pensar en como hacer para que se usen con un run() o algo así, para que funcionen sólas

public class Skill {
	private String name;
	private UUID id;
	private String description;
	private boolean pasiveState = false;

	public Skill(String name, String description) {
		this.name = name;
		this.id = UUID.randomUUID();
		this.description = description;
	}

	public String getName() {
		return this.name;
	}

	public String toString() {
		return this.name;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isPasiveState() {
		return pasiveState;
	}

	public void setPasiveState(boolean pasiveState) {
		this.pasiveState = pasiveState;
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