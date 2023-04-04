package main;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import enemy.Enemy_Spider;
import entity.Entity;

public class playerTest {
    public void setup() {
        Screen screen = new Screen();
        screen.setUpGame();
        screen.startGameThread();
    }

    @Test
    public void subTest() {
        setup();
        Screen screen = new Screen();
        screen.setUpGame();
        screen.startGameThread();
        // Player should start with 6 lives
        assertEquals(6, screen.getPlayerLife());
        // Player should start with 0 keys/score
        assertEquals(0, screen.getPlayerScore());
        // GAME-OVER if player life is 0
        int x = 0;
        x = screen.getPlayerLife();
        assertEquals(screen.gameOverState, x);


    }
}
