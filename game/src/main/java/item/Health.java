package item;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import main.GamePanel;
public class Health extends Item {

    public Health() {
        name = "Health";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/player/healthIcon.png"));
            image2 = ImageIO.read(getClass().getResourceAsStream("/player/healthIconEmpty.png"));



        } catch (IOException e) {
            System.out.println("problem loading key image");
            e.printStackTrace();
        }

    }

}
