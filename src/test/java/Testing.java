import org.example.GameCharacter;
import org.example.IAttack;
import org.example.Slash;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Testing {

    @Test
    public void TestHelp(){
        IAttack slash = new Slash();

        GameCharacter knight = new GameCharacter(slash, "Knight", 100, 100);
        assertEquals(100,knight.getMaxHealth());
    }



}
