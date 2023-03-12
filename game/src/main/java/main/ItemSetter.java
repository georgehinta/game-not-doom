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
        gp.items[0].x = 9 * gp.tileSize;
        gp.items[0].y = 14 * gp.tileSize;
    }
}
