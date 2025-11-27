package Cards;

import Elements.BaseCharacter;

public class CardVoid extends Card {

    public CardVoid() {
        super("SkillVOid", false);
    }

    @Override
    public String executeCard(BaseCharacter baseCharacter) {
        return "Hueco vacío";
    }
}
