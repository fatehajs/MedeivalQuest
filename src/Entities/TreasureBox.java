package Entities;

import Main.Game;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import utilz.LoadSave;

public class TreasureBox extends Entity {
    private BufferedImage image;
    private boolean collected=false;
    public TreasureBox(float x,float y){
        super(x,y,(int)(48*Game.scale),(int)(48*Game.scale));
      iniHitBox(x,y,width,height);
      loadImage();
    }
    
    private void loadImage(){
        image=LoadSave.GetSpriteAtlas(LoadSave.treasureboxImage);
     
    }
    
    public void render (Graphics g,int xLvlOffset){
        if(!collected){
            g.drawImage(image,(int)(hitbox.x-xLvlOffset),(int)hitbox.y,width,height,null);
            
        }
    }
    public boolean isCollected(){
        return collected;
    }
    public void collect(){
        collected=true;
    }
}
