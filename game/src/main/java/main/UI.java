package main;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class UI {

    GamePanel gp;
    static Font arial_40;

    public UI(GamePanel gp) {
        this.gp = gp;
        arial_40 = new Font("Arial", Font.PLAIN, 40);

    }


    public static void draw(Graphics2D g2) {
    /* TO ADD ONCE WE HAVE IMPLEMENTED OBJECTS/KEYS/HEALTH
        g2.setFont(arial_40);
        g2.setColor(Color.white);
        g2.drawString("Key = gp.player.hasKey ", 25,50);
    */

    }
}
