package Variantes;

import java.util.Arrays;

import Cards.CardVoid;
import Elements.Variants;
import TeamMembers.Yago;
import Utils.Pulleable;
import Utils.Rarity;

public class YagoTonto extends Variants implements Pulleable {

	public YagoTonto() {
		this(0);
	}

	public YagoTonto(int punteroSlot) {
		super("Yago Tonto", punteroSlot, Yago.class, Rarity.COMMON, getRandomSoulType());
		this.todas[0] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[1] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[2] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[3] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[4] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[5] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[6] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[7] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[8] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[9] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[10] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[11] = Arrays.asList(new CardVoid(), new CardVoid());
		this.todas[12] = Arrays.asList(new CardVoid(), new CardVoid());
		fillSkillSelector(punteroSlot); // esto va a rellenar las posibles skills a desbloquear a partir del
		// slotdeInicio
		System.out.println(skillSelector.getFirst().showOptions());
	}

}
