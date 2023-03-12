package item;
import java.io.IOException;

import javax.imageio.ImageIO;

import item.Item;


public class Barrier extends Item{
    
    public Barrier(){
        name = "barrier";
        try{
            image = ImageIO.read(getClass().getResourceAsStream("/objects/door.png"));
        } catch (IOException e){
            System.out.println("problem loading key image");
            e.printStackTrace();
        }
        collision = true; // NOTE THIS IS FOR TESTING PURPOSE;
    }
    
}
