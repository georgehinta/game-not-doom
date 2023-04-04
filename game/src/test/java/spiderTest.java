import enemy.Enemy_Spider;
import main.Screen;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import enemy.Enemy_Spider;
import entity.Entity;




public class spiderTest {

    @Test
    public void subTest(){

        Screen screen = new Screen();
        screen.setUpGame();
        Enemy_Spider a = screen.enemy[0];

        assertEquals(a.y, 192);
        a.update();
        assertEquals(a.y, 191);
    }
    
}
