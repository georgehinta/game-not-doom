package main;

import item.*;

import entity.Player;
import tile.TileManager;

import javax.swing.JPanel;
import java.awt.*;
import entity.Entity;
import enemy.Enemy_Spider;
import java.util.*;
import java.util.function.Supplier;

/**
 * GamePanel class - subclass of JPanel and works as the games 'screen'
 * Instantiates classes which include item setting, collision detection, UI,
 * and user input.
 */
public class Screen extends JPanel implements Runnable{
    //Screen settings
    final int originalTileSize = 16; //16x16 tile
    final int scale = 3; // should be 3;

    public final int tileSize = originalTileSize * scale; //48x48 tile
    public final int maxScreenCol = 20;
    public final int maxScreenRow = 20;
    public final int screenWidth = tileSize * maxScreenCol; //768 pixels
    public final int screenHeight = tileSize * maxScreenRow; //576 pixels

    //FPS - frames per second

    int FPS = 60;
    // Instantiate all classes
    public TileManager tileM = new TileManager(this);
    // User Input
    KeyHandler keyH = new KeyHandler(this);
    Thread gameThread;
    // Set items
    public ItemSetter iSetter = new ItemSetter(this);
    // Set collision
    public HitCheck hChecker = new HitCheck(this);
    
    public Player player = new Player(this,keyH);
    // Set player
    public Item items[] = new Item[10];
    // Set enemy
    public Enemy_Spider enemy[] = new Enemy_Spider[5];

    public int gameState;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int victoryState = 3;
    public final int gameOverState = 4;

    // Set UI
    public UI ui = new UI(this);


    public Screen(){

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

    }
    public void setUpGame(){

        iSetter.setItems();
        iSetter.setEnemies();
        gameState = playState;
    }
    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }
    /*
    //SLEEP METHOD GAME LOOP
    @Override
    public void run(){

        double drawInterval = 1000000000/FPS; //draw screen every 0.01666 seconds
        double nextDrawTime = System.nanoTime() + drawInterval;

        while(gameThread != null) {

            //1. Update: update info such as char position
            update();
            //2. Draw: draw the screen with the updated info
            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime/1000000;

                if(remainingTime < 0) {
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
*/
        //Delta game loop method
        public void run() {
            double drawInterval = 1000000000/FPS;
            double delta = 0;
            long lastTime = System.nanoTime();
            long currentTime;
            long timer = 0;
            int drawCount = 0;

            while (gameThread != null) {
                currentTime = System.nanoTime();
                delta += (currentTime - lastTime) / drawInterval;
                timer += (currentTime - lastTime);
                lastTime = currentTime;
                if(delta >= 1){
                    update();
                    repaint();
                    delta--;
                    drawCount++;
                }
                if(timer >= 1000000000) {
                    System.out.println("FPS: " + drawCount);
                    drawCount = 0;
                    timer = 0;

                }
            }
        }
        public void update() {
            // game over if health == 0
            if (player.life == 0) {
                gameState = gameOverState;

                
            }
            if (gameState == playState) {
                player.update();
                for (int i = 0; i < enemy.length; i++){
                    if (enemy[i] != null){
                        enemy[i].update();
                    }
                }
            } 
            if (gameState == pauseState) {
                // do nothing for now
            }
            if (gameState == victoryState) {
                // do nothing for now
            }
            if (gameState == gameOverState) {
                // do nothing for now
            }

        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D)g;
            tileM.draw(g2);
            /* if (items[0] != null){
                items[0].draw(g2, this);
            } */
            for (int i = 0; i <items.length;i++){
                if (items[i] != null){
                    items[i].draw(g2, this);
                }
            }
            for (int i = 0; i < enemy.length; i++){
                if (enemy[i] != null){
                    enemy[i].draw(g2);
                }
            }
            player.draw(g2);
            // UI
            ui.draw(g2);
            g2.dispose();


        }

        public int[] getPlayerCoord(){
            int arr[] = new int[2];
            arr[0] = player.x;
            arr[1] = player.y;
            return arr;
        }

        public String pathfind(int[] from, int[] to){

            return tileM.pathfind(from,to);

        }
    }


