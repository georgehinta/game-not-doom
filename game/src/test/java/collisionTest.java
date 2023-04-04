import org.junit.Test;

import entity.Player;
import main.HitCheck;
import main.Screen;

import static org.junit.Assert.assertEquals;

public class collisionTest {


    @Test 
    public void test(){

        Screen screen = new Screen();
        screen.setUpGame();
        Player p = screen.player;
        p.x = 40;
        p.y = 32;
        p.direction = "left";

        HitCheck hc = screen.hChecker;
        hc.CheckTile(p);
        assertEquals(p.collisionOn, true);
    }

}
