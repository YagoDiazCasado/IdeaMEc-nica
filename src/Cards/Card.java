package Cards;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import Elements.BaseCharacter;

//Esto hay que hacer que parezca más una Skill, poner más detalle como uso de stats, o incluso pensar en como hacer para que se usen con un run() o algo así, para que funcionen sólas

public abstract class Card {
    private String name;
    private UUID id;
    protected String description;
    protected boolean pasiveState = false;
    protected Map<String, Integer> statsEffect = new HashMap<>();
    protected int stateTurns; // por si una skill se convierte en pasiva durante x turnos. Para que se marque
                              // como tal durante ese tiempo

    public Card(String name, boolean pasiva) {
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
        Card skill = (Card) o;
        return id == skill.id;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }

    public void checkCard(BaseCharacter baseCharacter) {
        if (this.pasiveState) { // suma stats
            statsEffect.keySet().forEach(
                    key -> baseCharacter.getStatsModified().put(key,
                            statsEffect.get(key) + baseCharacter.getStats().get(key)));
        }
        if (this.stateTurns == 1) { // esto solo puede hacerlo una carta activa que se convierta
                                    // temporalmente en
            // pasiva, porque las pasivas nat son infinitas
            this.pasiveState = false; // vuelve a ser una activa
            this.stateTurns = 0;
        } else if (this.stateTurns > 0) {
            this.stateTurns--; // aqui aún le quedan turnos
        }
        // Si es 0, es o porque la activa into pasiva aun no se ha activado, o porque es
        // una pasiva nat
        // No todas las activas se conveirten en pasivas, sólo algunas
        // Las que sí, deberán tener la modificación de stats especificada en la lista,
        // porque se leera cuando sean activas y se checkeen las cartas en cada acción
    }

    public abstract String executeCard(BaseCharacter baseCharacter);

}