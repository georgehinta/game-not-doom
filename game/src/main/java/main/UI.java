package main;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.lang.Boolean;

public class UI {
    GamePanel gp;
    Font arial_40;
    BufferedImage keyImage;
    double playTime;
    DecimalFormat dFormat = new DecimalFormat("#0.00");
    public UI(GamePanel gp) {
        this.gp = gp;
        arial_40 = new Font("Arial", Font.PLAIN, 40);
        // To display key image
        Boolean david_import_failed = false;
         
        try {
            keyImage = ImageIO.read(new File("game/src/main/resources/objects/key.png"));
        }catch(IOException e) {
            //e.printStackTrace();
            System.out.println("david's implementation failed, going over to og implementation");
            david_import_failed = true;
        }
        if (david_import_failed){
            
            try{
                keyImage = ImageIO.read(getClass().getResourceAsStream("/objects/key.png"));
            } catch (IOException e){
                System.out.println("problem loading key image");
                e.printStackTrace();
            }
        }
    }

    public void draw(Graphics2D g2) {
    // TO ADD ONCE WE HAVE IMPLEMENTED OBJECTS/KEYS/HEALTH
        g2.setFont(arial_40);
        g2.setColor(Color.white);
        g2.drawImage(keyImage, gp.tileSize/2, gp.tileSize/5, gp.tileSize, gp.tileSize, null);
        g2.drawString("x "+ gp.player.keyCount , 70,46);

        // time

        playTime +=(double)1/60;
        g2.drawString("Time:" + dFormat.format(playTime), gp.tileSize*15, 46);



    }
}
