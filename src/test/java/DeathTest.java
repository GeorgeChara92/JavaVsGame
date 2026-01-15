import org.example.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeathTest {

    @Test
    public void Death(){
        IAttack slash = new Slash();

        GameCharacter knight = new GameCharacter(slash, "Knight", 100, 0);

        assertThrows(CharacterDeadException.class, ()->Main.startBattle(knight)) ;
    }

}
