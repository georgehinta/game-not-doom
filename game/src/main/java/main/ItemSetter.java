package main;

import item.Key;
import main.GamePanel;

public class ItemSetter {

    GamePanel gp;

    public ItemSetter(GamePanel gp){
        this.gp = gp;
    }
    
    public void setItems(){
        gp.items[0] = new Key();
        gp.items[0].x = 1 * gp.tileSize;
        gp.items[0].y = 1 * gp.tileSize;
    }
}
