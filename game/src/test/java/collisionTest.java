import org.junit.Test;

import enemy.Enemy_Spider;

import org.junit.Before;

import entity.Player;
import main.HitCheck;
import main.Screen;

import static org.junit.Assert.assertEquals;

import java.beans.Transient;

public class collisionTest {

    private Screen screen;

    private Player p;
    private Enemy_Spider enemy;

    private HitCheck hc;

    @Before
    public void setup(){
        screen = new Screen();
        screen.setUpGame();
        p = screen.player;
        hc = screen.hChecker;
        enemy = screen.enemy[0];
    }

    @Test 
    public void test(){

        p.x = 40;
        p.y = 32;
        p.direction = "left";

        hc.CheckTile(p);
        assertEquals(p.collisionOn, true);
    }

    @Test
    public void test2(){
        int a = hc.checkItem(p,true);
        assertEquals(a, 999);

    }

    @Test 
    public void test3(){
        hc.checkEnt(p, enemy);
        assertEquals(p.collisionOn, false);
    }


}
