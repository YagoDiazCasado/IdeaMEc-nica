package Skills;

import Elements.BaseCharacter;

public class SkillVOid extends Skill {

    public SkillVOid() {
        super("SkillVOid", false);
    }

    @Override
    public String executeSkill(BaseCharacter baseCharacter) {
        return "Hueco vacío";
    }

}
