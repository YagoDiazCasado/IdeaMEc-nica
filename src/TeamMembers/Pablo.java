package TeamMembers;

import Elements.BaseCharacter;
import Elements.TeamMember;
import Variantes.PabloBase;

public class Pablo extends TeamMember {

    public Pablo() {
        super(new PabloBase());
    }

    public Pablo(BaseCharacter b) {
        super(b);
    }
}
