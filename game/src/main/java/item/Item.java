package item;

import java.awt.image.BufferedImage;
import java.awt.*;
import main.GamePanel;
/**
 * Item Superclass
 */
public class Item{

    public BufferedImage image;
    public BufferedImage image2;
    public BufferedImage image3;

    public String name;
    public boolean collision = false;
    public int x, y; 


    public void draw(Graphics2D g2, GamePanel gp){
        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
    }
}