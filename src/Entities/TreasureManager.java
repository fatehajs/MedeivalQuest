package Entities;

import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import states.Playing;
import utilz.LoadSave;
import utilz.SoundPlayer;

public class TreasureManager {
   private Playing playing;
   private ArrayList<TreasureBox>treasures=new ArrayList<>();
   
   public TreasureManager(Playing playing){
       this.playing=playing;
       loadTreasures();
   }
   private void loadTreasures(){
       treasures=LoadSave.GetTreasures();
   }
   public void update(){
       
   }
   public void draw(Graphics g,int xLvlOffset){
       for(TreasureBox t: treasures){
           t.render(g,xLvlOffset);
       }
   }
   public void checkPlayerCollision(Rectangle2D.Float playerHitBox){
       for(TreasureBox t: treasures){
           
           if(!t.isCollected() && playerHitBox.intersects(t.getHitbox())){
               t.collect();
               SoundPlayer.playSound("trunk.wav");
               playing.increasePlayerScore(10);
               
           }
       }
       }
   }


