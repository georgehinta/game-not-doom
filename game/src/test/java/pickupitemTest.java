import main.Screen;
import entity.Player;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class pickupitemTest {
    // 0,1,2 are keys
    // 3 is barrier
    // 4 is victory tile
    // 5,6,7 traps
    // 8 is bonus
    @Test
    public void subTest() {
        // Player player = new Player(Screen, keyH);
        Screen screen = new Screen();
        screen.setUpGame();
        screen.startGameThread();
        // Check if initialization works
        assertEquals(screen.getPlayerKeyCount(), 0);
        // Check if picking up a key changes player key count to 1.
        screen.player.pickUpItem(0);
        assertEquals(screen.getPlayerKeyCount(), 1);
        // Check if player health becomes 4 after hitting a trap
        screen.player.pickUpItem(5);
        assertEquals(screen.getPlayerLife(), 4);
        // Check if bonus item adds 3
        screen.player.pickUpItem(8);
        assertEquals(screen.getPlayerKeyCount(), 4);
        // Check if hitting victory tile changes game-state to victory-state
        screen.player.pickUpItem(4);
        assertEquals(screen.victoryState, screen.gameState);
        // Check if hitting exit barrier reduces keycount by 3
        screen.player.pickUpItem(3);
        assertEquals(screen.getPlayerKeyCount(), 1);


    }

}

