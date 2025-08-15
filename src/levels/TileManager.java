package levels;

import Main.Game;
import utilz.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;

public class TileManager {
    private Game game;
    private BufferedImage[] levelSprite;
    private Tile levelOne;
    //private BufferedImage[] tileSprites;
 // private int[][] levelData;

    public TileManager(Game game) {
        this.game = game;
        importOutsideSprites();
       levelOne=new Tile(LoadSave.GetLevelData());
    }

     private void importOutsideSprites() {
 BufferedImage img=LoadSave.GetSpriteAtlas(LoadSave.LEVEL_ATLAS);
      levelSprite=new BufferedImage[48];
       for(int j=0;j<4;j++)
           for(int i=0;i<12;i++)
            { int index = j*12+i;
              levelSprite[index]=img.getSubimage(i*32,j*32,32,32);
    }}


    public void draw(Graphics g,int lvloffset) {
       for (int j = 0; j < Game.tilesInHeight; j++)
           for (int i = 0; i < levelOne.getLevelData()[0].length; i++) {
              int index = levelOne.getSpriteIndex(i, j);
        g.drawImage(levelSprite[index], Game.tilesSize*i-lvloffset,Game.tilesSize*j,Game.tilesSize,Game.tilesSize , null);
    }
        }
    public void update() {
    }
    public Tile getCurrentLevel(){
        return levelOne;
    }

    
}