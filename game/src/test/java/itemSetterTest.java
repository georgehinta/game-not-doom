import enemy.Enemy_Spider;
import item.*;
import main.ItemSetter;
import main.Screen;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class itemSetterTest {

    private ItemSetter itemSetter;
    private Screen screen;
    @Before
    public void setup(){
        screen = new Screen();
        itemSetter = new ItemSetter(screen);
    }

    @Test
    public void setEnemies(){
        //act
        itemSetter.setEnemies();
        //assert
        Assert.assertEquals(Enemy_Spider.class, screen.enemy[0].getClass());
        Assert.assertEquals(16 * screen.tileSize, screen.enemy[0].x);
    }

    @Test
    public void setItems(){
        //act
        itemSetter.setItems();
        //assert
        for(int i = 0; i < 9; i++) {
            if (i<3) {
                Assert.assertEquals(Key.class, screen.items[i].getClass());
            } else if (i == 3) {
                Assert.assertEquals(Barrier.class, screen.items[i].getClass());
            } else if (i == 4) {
                Assert.assertEquals(Victory.class, screen.items[i].getClass());
            } else if (i >= 5 && i < 8) {
                Assert.assertEquals(Trap.class, screen.items[i].getClass());
            } else if (i == 8) {
                Assert.assertEquals(BonusItem.class, screen.items[i].getClass());
            }
        }
    }

}
