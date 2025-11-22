package TeamMembers;

import Elements.BaseCharacter;
import Elements.TeamMember;
import Variantes.YagoBase;

public class Yago extends TeamMember {

    public Yago() {
        super(new YagoBase());
    }

    public Yago(BaseCharacter b) {
        super(b);
    }
}
