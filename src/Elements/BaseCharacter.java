package Elements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Stack;
import java.util.UUID;

import Cards.Card;
import Utils.Rarity;
import Utils.SoulType;

public abstract class BaseCharacter { // a esta clase la creas con una versión Base haciendo
										// herencia y le puedes añadir variantes. Mirar Variants
										// para entender

	protected String name; // Siempre se llaman Nombre+Base
	protected int level;
	protected double exp;
	protected double expNextLevel;
	protected UUID id;
	protected Rarity rarity;
	protected SoulType soulType; // si las variantes coinciden, mejora sus stats. Esto está siemrpe randomizado
	// El BaseCharacter porta las estadísticas, así la clase que lo ehrede puede
	// poner las suyas propias y sirve de marco par aque todos tengan los mismos
	// apartados. Además, Abre la posibilidad de que las versiones base puedena
	// tener distintas características. YAgoBase o YagoBase+, así hay más incentivo
	// de conseguri Bases y volver a empezar. Pon que inicias con tu Yago Base e
	// inviertens variantes en él, pero luego te toca un YagoBase++ con mejores
	// stats, vas a tener que iniciar una nueva build en esa base, pero va a merecer
	// la pena, y e ahí el incentivo
	protected Map<String, Integer> stats = new HashMap<>();
	protected Map<String, Integer> statsModified = new HashMap<>();

	// Estaría bien cambiar esto por una pila
	protected Stack<Variants> appliedVersions = new Stack<Variants>();

	protected List<Card> skillList = new ArrayList<Card>(); // hacer para rellenarla

	public BaseCharacter(String n) {
		this.name = n;
		this.level = 0;
		this.exp = 0;
		this.expNextLevel = 100;
		this.id = UUID.randomUUID();
		stats.put("vida", 0);
		stats.put("ataque", 0);
		stats.put("defensa", 0);
		stats.put("velocidad", 0);
		stats.put("precision", 0);
		stats.put("evasión", 0);
		stats.put("critico", 0);
		stats.put("critico_dano", 0);
		stats.put("vida_maxima", 0);
		stats.put("ataque_maximo", 0);
		stats.put("defensa_maxima", 0);
		stats.put("velocidad_maxima", 0);
		stats.put("precision_maxima", 0);
		stats.put("evasión_maxima", 0);
		stats.put("critico_maxima", 0);
		stats.put("critico_dano_maxima", 0);
		statsModified.putAll(stats);
		soulType = getRandomSoulType();
	}

	public void addExp(double exp) {
		this.exp += exp;
		if (this.exp >= this.expNextLevel) {
			this.levelUp();
		}
	}

	public void setRarity() {
		this.rarity = Rarity.COMMON;
	}

	public void setSoulType() {
		this.soulType = getRandomSoulType();
	}

	public SoulType getSoulType() {
		return this.soulType;
	}

	public static SoulType getRandomSoulType() {
		SoulType[] values = SoulType.values();
		return values[new Random().nextInt(values.length)];
	}

	public void levelUp() {
		this.level++;
		this.exp = 0;
		this.expNextLevel *= 1.1;
	}

	public void checkSkills() { // comprueba las skills y mira si son pasivas o no para alterar las stats. Esto
								// se ejecuta cada vez que se ejecuta una acción
		for (int i = 0; i < skillList.size(); i++) {
			skillList.get(i).checkCard(this);
		}
	}

	public void useCard(int slot) {
		checkSkills();
		skillList.get(slot).executeCard(this);
	}

	public void multiLevelUp(int times) {
		for (int i = 0; i < times; i++) {
			this.levelUp();
		}
	}

	public String showStats() {
		StringBuilder s = new StringBuilder();
		for (int i = 0; i < stats.keySet().size(); i++) {
			s.append(stats.keySet().toArray()[i] + " : " + stats.get(stats.keySet().toArray()[i]) + "\n"); // porque las
																											// key son
																											// String
		}
		return s.toString();
	}

	@Override
	public String toString() {
		StringBuilder s = new StringBuilder();
		s.append("BaseCharacter [name=" + name + "]------------------------------");
		for (int i = 0; i < appliedVersions.size(); i++) {
			int levels = appliedVersions.get(i).getSkillTree().size();
			s.append("[" + levels + " niveles en la variante " + appliedVersions.get(i).getVersionName() + "]:\n");
		}
		s.append("------------------------------------");
		return s.toString();
	}

	public void addVariants(Variants v, User s) { // NUNCA se le pone el nivel a las variantes por constructor.
		s.getVariantsStorage().remove(v);
		appliedVersions.push(v);
		v.setSlotInicio(this.level);
		if (v.getSoulType() == this.soulType) {
			switch (this.soulType) {
				case ORO:
					stats.put("vida", (int) (stats.get("vida") * 1.1));
					stats.put("defensa", (int) (stats.get("defensa") * 1.1));
					stats.put("precision", (int) (stats.get("precision") * 1.1));
					stats.put("critico", (int) (stats.get("critico") * 1.1));
					break;
				case PLATA:
					stats.put("velocidad", (int) (stats.get("velocidad") * 1.05));
					stats.put("evasion", (int) (stats.get("evasion") * 1.05));
					stats.put("critico_dano", (int) (stats.get("critico_dano") * 1.05));
					break;
				case BRONCE:
					stats.put("velocidad", (int) (stats.get("velocidad") * 1.02));
					stats.put("precision", (int) (stats.get("precision") * 1.02));
					stats.put("evasion", (int) (stats.get("evasion") * 1.02));
					break;
				case HIERRO:
					stats.put("vida", (int) (stats.get("vida") * 0.9));
					stats.put("defensa", (int) (stats.get("defensa") * 0.9));
					break;
				case COBRE:
					stats.put("ataque", (int) (stats.get("ataque") * 0.8));
					break;
			}
		}
	}

	public void unlockSkill(Card seleccionada) { // piden las opciones de este nivel accediendo a la variante
		int slotInicio = appliedVersions.size() - 1;
		skillList.add(seleccionada);
		appliedVersions.peek().unlockSkill(slotInicio);
		levelUp(); // Es decir, que se desbloquea skill AL FINAL del nivel.
		// Esto quiere decir que a la hora de escoger skill, se pide la elección del
		// nivel actual, no el slot de la variante
	}

	// Desde fuera hay que pedir el getOptions para poder pillarla
	public String showNextLevelUp() {
		return appliedVersions.peek().getSkillSelector().get(this.level).showOptions(); // falla porque no hay eleccion
																						// aún
	}

	public String showSkills() {
		StringBuilder s = new StringBuilder();
		for (int i = 0; i < appliedVersions.size(); i++) {
			Variants v = appliedVersions.get(i);
			s.append("-----------------------------De la variante " + v.getVersionName()
					+ "------------------------------------\n");
			for (int j = 0; j < v.getSkillTree().size(); j++) {
				s.append("Nivel " + (i + j + 1) + " = " + v.getSkillForSlot(j).getName() + "\n");
			}
		}
		return s.toString();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null)
			return false;
		if (!(obj instanceof BaseCharacter))
			return false;
		BaseCharacter other = (BaseCharacter) obj;
		return this.id.equals(other.id);
	}

	public String showVariants() {
		return appliedVersions.toString();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Variants> getAppliedVersions() {
		return appliedVersions;
	}

	public void setAppliedVersions(Stack<Variants> appliedVersions) {
		this.appliedVersions = appliedVersions;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public Map<String, Integer> getStats() {
		return stats;
	}

	public void setStats(Map<String, Integer> stats) {
		this.stats = stats;
	}

	public Rarity getRarity() {
		return rarity;
	}

	public void setRarity(Rarity rarity) {
		this.rarity = rarity;
	}

	public Map<String, Integer> getStatsModified() {
		return statsModified;
	}

	public void setStatsModified(Map<String, Integer> statsModified) {
		this.statsModified = statsModified;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	public void setExp(double exp) {
		this.exp = exp;
	}

	public void setExpNextLevel(double expNextLevel) {
		this.expNextLevel = expNextLevel;
	}

	public double getExp() {
		return exp;
	}

	public double getExpNextLevel() {
		return expNextLevel;
	}

}
