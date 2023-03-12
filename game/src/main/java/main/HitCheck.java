package main;

import entity.Entity;
import main.GamePanel;

/**
 * equivalent to video 6 topic
 * due to not using player traking camera and world coordinate, tile counting methods are different
 */
public class HitCheck {
    GamePanel gp;

    public HitCheck(GamePanel gp){
        this.gp = gp;
    }
    public void CheckTile(Entity ent){

        int entLeftX = ent.x + ent.collisionBox.x;
        int entRightX = ent.x + ent.collisionBox.x + ent.collisionBox.width;
        int entTopY = ent.y + ent.collisionBox.y;
        int entBottomY = ent.y + ent.collisionBox.y + ent.collisionBox.height;

        int entLeftCol = entLeftX/gp.tileSize;
        int entRightCol = entRightX/gp.tileSize;
        int entTopRow = entTopY/gp.tileSize;
        int entBotRow = entBottomY/gp.tileSize;

        int tile1, tile2;

        switch(ent.direction){
            case "up":
                entTopRow = (entTopY - ent.speed)/gp.tileSize;
                tile1 = gp.tileM.mapTileNum[entLeftCol][entTopRow];
                tile2 = gp.tileM.mapTileNum[entRightCol][entTopRow];
                if (gp.tileM.tile[tile1].collision == true || gp.tileM.tile[tile2].collision == true){
                    ent.collisionOn = true;
                }
                break;
            case "down":
                entBotRow = (entBottomY + ent.speed)/gp.tileSize;
                tile1 = gp.tileM.mapTileNum[entLeftCol][entBotRow];
                tile2 = gp.tileM.mapTileNum[entRightCol][entBotRow];
                if (gp.tileM.tile[tile1].collision == true || gp.tileM.tile[tile2].collision == true){
                    ent.collisionOn = true;
                }
                break;
            case "left":
                entLeftCol = (entLeftX - ent.speed)/gp.tileSize;
                tile1 = gp.tileM.mapTileNum[entLeftCol][entTopRow];
                tile2 = gp.tileM.mapTileNum[entLeftCol][entBotRow];
                if (gp.tileM.tile[tile1].collision == true || gp.tileM.tile[tile2].collision == true){
                    ent.collisionOn = true;
                }
                break;
            case "right":
                entRightCol = (entRightX + ent.speed)/gp.tileSize;
                tile1 = gp.tileM.mapTileNum[entRightCol][entTopRow];
                tile2 = gp.tileM.mapTileNum[entRightCol][entBotRow];
                if (gp.tileM.tile[tile1].collision == true || gp.tileM.tile[tile2].collision == true){
                    ent.collisionOn = true;
                }
                break;
        }
        
    }
}
