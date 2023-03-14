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
import item.Health;
import item.*;

public class UI {
    GamePanel gp;
    Graphics2D g2;
    Font arial_40;
    BufferedImage keyImage;
    BufferedImage health_full, health_empty, health_half;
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

        // Set up health UI
        Item health = new Health(gp);
        health_full = health.image;
        health_empty = health.image2;
        health_half = health.image3;

    }

    public void draw(Graphics2D g2) {
        // TO ADD ONCE WE HAVE IMPLEMENTED OBJECTS/KEYS/HEALTH
        this.g2=g2;
        g2.setFont(arial_40);
        g2.setColor(Color.white);
        g2.drawImage(keyImage, gp.tileSize / 2, gp.tileSize / 5, gp.tileSize, gp.tileSize, null);
        g2.drawString("x " + gp.player.keyCount, 70, 46);
        drawPlayerLife();
        if (gp.gameState == gp.playState){
<<<<<<< HEAD

            g2.drawImage(keyImage, gp.tileSize / 2, gp.tileSize / 5, gp.tileSize, gp.tileSize, null);
            g2.drawString("x " + gp.player.keyCount, 70, 46);
            drawPlayerLife();
=======
>>>>>>> 33af004e526757152337ce7372aea11c3d0691d9
            // time
            playTime += (double) 1 / 60;
            g2.drawString("Time:" + dFormat.format(playTime), gp.tileSize * 15, 46);
        } 
        if (gp.gameState == gp.pauseState) {
            if(g2.getColor() == Color.white) {
                g2.setColor(Color.black);
            }
            else {
                g2.setColor(Color.white);
            }
            pauseScreen();
        }
        if (gp.gameState == gp.victoryState) {
            victoryScreen();
        }
        if (gp.gameState == gp.gameOverState) {
            gameOverScreen();
        }
    }

    public void pauseScreen(){
        String text = "PAUSED";
        int x = alignTextCenter(text);
        int y = gp.screenHeight/2;
        g2.drawString(text,x,y);
    }
    
    public void victoryScreen() {
        g2.setColor(Color.black);
        String text = "VICTORY!";
        int x = alignTextCenter(text);
        int y = gp.screenHeight/2;
        g2.drawString(text,x,y);
    }

    public void gameOverScreen() {
        g2.setColor(Color.red);
        String text = "GAME OVER";
        int x = alignTextCenter(text);
        int y = gp.screenHeight/2;
        g2.drawString(text,x,y);
    }

    /**
     * equivalent function to video's getXforCenteredText
     * @param text
     * @return
     */
    public int alignTextCenter(String text){
        
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        return gp.screenWidth/2 - length/2;
    }

    // ADD THIS INSIDE 'GAMESTATE == PLAYSTATE ONCE IMPLEMENETED
     public void drawPlayerLife() {

            int x = gp.tileSize*3;
            int y = gp.tileSize/4;
            int i = 0;
            // Set up empty life icons
            while( i < gp.player.maxLife/2) {
<<<<<<< HEAD
                g2.drawImage(health_empty, x,y, gp.tileSize, gp.tileSize, null);
=======

                g2.drawImage(health_empty, x, y, gp.tileSize, gp.tileSize, null);
                i++;
                x += gp.tileSize;
            }
            // Resetting x,y,i
             x = gp.tileSize*3;
             y = gp.tileSize/4;
            i = 0;
            // Display current Life - draw over empty life icons
            while (i < gp.player.life) {
                g2.drawImage(health_half, x,y, gp.tileSize, gp.tileSize,null);
                i++;
                if (i < gp.player.life) {
                    g2.drawImage(health_full, x,y, gp.tileSize, gp.tileSize, null);
                }
>>>>>>> 33af004e526757152337ce7372aea11c3d0691d9
                i++;
                x += gp.tileSize;
            }

<<<<<<< HEAD
    }
}
=======

        }
>>>>>>> 33af004e526757152337ce7372aea11c3d0691d9

    }


