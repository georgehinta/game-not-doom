package enemy;

import entity.Entity;
import main.GamePanel;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Enemy_Spider extends Entity{

    GamePanel gp;

    public Enemy_Spider(GamePanel gp){
        this.gp = gp;

        name = "spider";
        speed = 1;
        maxLife = 4;
        life = maxLife;

        collisionBox = new Rectangle(gp.tileSize/6,gp.tileSize/3, gp.tileSize*2/3, gp.tileSize*2/3);

        getImage();
    }

    public void getImage(){
        up1 = setImage("/enemy/enemyUp1");
        up2 = setImage("/enemy/enemyUp2");
        left1 = setImage("/enemy/enemyLeft1");
        left2 = setImage("/enemy/enemyLeft2");
        right1 = setImage("/enemy/enemyRight1");
        right2 = setImage("/enemy/enemyRight2");
        down1 = setImage("/enemy/enemyDown1");
        down2 = setImage("/enemy/enemyDown2");
    }

    public void draw(Graphics2D g2){
        //BufferedImage image = setImage("/enemy/enemyUp1");
        g2.drawImage(up1, x, y, gp.tileSize, gp.tileSize, null);
    }

    
}
