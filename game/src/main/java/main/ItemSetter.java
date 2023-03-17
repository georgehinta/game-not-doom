package main;
import java.util.Random;
import item.Key;
import item.Barrier;
import item.BonusItem;
import item.Victory;
import item.Trap;
import enemy.Enemy_Spider;
/**
 * ItemSetter class, in charge of setting all items on the board.
 * All items have a set starting location, except for the bonus item.
 */
public class ItemSetter {

    Screen gp;

    /**
     * Setting up random values for bonus item
     */
    Random r = new Random();
    int int_random1 = r.nextInt(5)+10;
    int int_random2 = r.nextInt(5)+10;
    // ItemSetter constructor, which calls GamePanel
    public ItemSetter(Screen gp){
        this.gp = gp;
    }

    /**
     * initialize enemies and place them on the map
     */
    public void setEnemies(){
        gp.enemy[0] = new Enemy_Spider(gp);
        gp.enemy[0].x = 16 *gp.tileSize;
        gp.enemy[0].y = 4 *gp.tileSize;

        gp.enemy[1] = new Enemy_Spider(gp);
        gp.enemy[1].x = 16 *gp.tileSize;
        gp.enemy[1].y = 17 *gp.tileSize;
        
    }
    
    /**
     * initialize items and place them on the map 
     */
    public void setItems(){

        // Keys - 3 Key tiles
        gp.items[0] = new Key();
        gp.items[0].x = 9 * gp.tileSize;
        gp.items[0].y = 14 * gp.tileSize;

        gp.items[1] = new Key();
        gp.items[1].x = 16 * gp.tileSize;
        gp.items[1].y = 9 * gp.tileSize;

        gp.items[2] = new Key();
        gp.items[2].x = 2 * gp.tileSize;
        gp.items[2].y = 11 * gp.tileSize;

        gp.items[3] = new Barrier();
        gp.items[3].x = 18 * gp.tileSize;
        gp.items[3].y = 17 * gp.tileSize;

        // Bonus item - 1 Bonus item tile
        gp.items[4] = new BonusItem();
        gp.items[4].x = int_random1 * gp.tileSize;
        gp.items[4].y = int_random2 * gp.tileSize;
      //  System.out.println(int_random1);
       // System.out.println(int_random2);

        // Victory - 1 Victory tile
        gp.items[5] = new Victory();
        gp.items[5].x = 18 * gp.tileSize;
        gp.items[5].y = 18 * gp.tileSize;

        // Trap - 3 Trap tiles
        gp.items[6] = new Trap();
        gp.items[6].x = 11 * gp.tileSize;
        gp.items[6].y = 4 * gp.tileSize;

        gp.items[7] = new Trap();
        gp.items[7].x = 12 * gp.tileSize;
        gp.items[7].y = 4 * gp.tileSize;

        gp.items[8] = new Trap();
        gp.items[8].x = 10 * gp.tileSize;
        gp.items[8].y = 17 * gp.tileSize;
    }
}
