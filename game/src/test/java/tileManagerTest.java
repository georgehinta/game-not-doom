import main.Screen;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import tile.Tile;
import tile.TileManager;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.junit.Assert.assertEquals;

public class tileManagerTest {

    private TileManager tileManager;

    private Screen screen;

    @Before
    public void setup(){

        screen = new Screen();
        tileManager = new TileManager(screen);

    }

    @Test
    public void getTileType(){
        //arrange
        int col = 0;
        int row = 0;
        //act
        int result = tileManager.getTileType(col, row);
        //assert
        Assert.assertEquals(1, result);
    }

    @Test
    public void tileCollidable(){
        //arrange
        int a = 0;
        //act
        Boolean result = tileManager.tileCollidable(a);
        //assert
        Assert.assertNotNull(result);
        Assert.assertFalse("the result at position 0 should be false. the tile is not collidable.", result);
    }

    @Test
    public void pathFind(){
        //arrange
        int[] from = new int[] {100,20};
        int[] to = new int[] {300,20};
        //act
        String path = tileManager.pathfind(from, to);
        //assert
        String moves[] = path.split("\\s+");
        assertEquals("right", moves[1]);
    }

    @Test
    public void getTileImage(){
        //act
        tileManager.getTileImage();
        //assert
        Assert.assertEquals(10, tileManager.tile.length);
        Assert.assertEquals(Tile.class, tileManager.tile[1].getClass());
        Assert.assertNotNull(tileManager.tile[1].image);
        Assert.assertTrue(tileManager.tile[1].collision);

    }

    @Test
    public void draw(){
        //arrange
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = image.createGraphics();
        //act
        tileManager.draw(graphics2D);
        //assert
        Assert.assertTrue(screen.tileSize > 0);

    }

}
