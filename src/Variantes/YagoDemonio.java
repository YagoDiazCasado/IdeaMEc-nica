package Variantes;

import java.util.Arrays;

import Elements.Variants;
import Skills.Skill;
import Skills.SkillVOid;
import TeamMembers.Yago;
import Utils.Pulleable;
import Utils.Rarity;

public class YagoDemonio extends Variants implements Pulleable { // Como no tiene nada se debería rellenar con huecos
																	// perdidos

	public YagoDemonio() {
		this(0);
	}

	public YagoDemonio(int punteroSlot) {
		super("Yago Demonio", punteroSlot, Yago.class);
		this.todas[0] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[1] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[2] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[3] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[4] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[5] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[6] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[7] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[8] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[9] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[10] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[11] = Arrays.asList(new SkillVOid(), new SkillVOid());
		this.todas[12] = Arrays.asList(new SkillVOid(), new SkillVOid());
		fillSkillSelector(punteroSlot); // esto va a rellenar las posibles skills a desbloquear a partir del
		// slotdeInicio
		System.out.println(skillSelector.getFirst().showOptions());
	}

	@Override
	public void setRarity() {
		this.rarity = Rarity.LEGENDARY;
	}

}
