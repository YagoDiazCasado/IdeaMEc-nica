package Skills;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import Elements.BaseCharacter;

//Esto hay que hacer que parezca más una Skill, poner más detalle como uso de stats, o incluso pensar en como hacer para que se usen con un run() o algo así, para que funcionen sólas

public abstract class Skill {
    private String name;
    private UUID id;
    private String description;
    private boolean pasiveState = false;
    protected Map<String, Integer> statsEffect = new HashMap<>();

    public Skill(String name, boolean pasiva) {
        this.name = name;
        this.id = UUID.randomUUID();
        this.pasiveState = pasiva;
        statsEffect.put("vida", 0);
        statsEffect.put("ataque", 0);
        statsEffect.put("defensa", 0);
        statsEffect.put("velocidad", 0);
        statsEffect.put("precision", 0);
        statsEffect.put("evasión", 0);
        statsEffect.put("critico", 0);
        statsEffect.put("critico_dano", 0);
        statsEffect.put("vida_maxima", 0);
        statsEffect.put("ataque_maximo", 0);
        statsEffect.put("defensa_maxima", 0);
        statsEffect.put("velocidad_maxima", 0);
        statsEffect.put("precision_maxima", 0);
        statsEffect.put("evasión_maxima", 0);
        statsEffect.put("critico_maxima", 0);
        statsEffect.put("critico_dano_maxima", 0);
    }

    public void setStatsEffect(String key, int value) {
        this.statsEffect.put(key, statsEffect.get(key) + value);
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

    public void checkSkill(BaseCharacter baseCharacter) {
        if (this.pasiveState) { // suma stats
            statsEffect.keySet().forEach(
                    key -> baseCharacter.getStatsModified().put(key,
                            statsEffect.get(key) + baseCharacter.getStats().get(key)));
        }
    }

    public abstract String executeSkill(BaseCharacter baseCharacter);

}