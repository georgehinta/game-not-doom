package main;

import item.Key;
import item.Barrier;
import item.BonusItem;
import item.Victory;
public class ItemSetter {

    GamePanel gp;

    public ItemSetter(GamePanel gp){
        this.gp = gp;
    }
    
    public void setItems(){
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

        // Bonus item
        gp.items[4] = new BonusItem();
        gp.items[4].x = 13 * gp.tileSize;
        gp.items[4].y = 15 * gp.tileSize;

        // Victory
        gp.items[5] = new Victory();
        gp.items[5].x = 18 * gp.tileSize;
        gp.items[5].y = 18 * gp.tileSize;



    }
}
