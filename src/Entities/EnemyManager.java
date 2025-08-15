package Entities;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import states.Playing;
import utilz.Constants.EnemyConstants;
import static utilz.Constants.EnemyConstants.GetSpriteAmount;
import static utilz.Constants.EnemyConstants.dead;

import static utilz.Constants.EnemyConstants.snake;
import static utilz.Constants.EnemyConstants.snake_height;
import static utilz.Constants.EnemyConstants.snake_height_dif;
import static utilz.Constants.EnemyConstants.snake_width;
import static utilz.Constants.EnemyConstants.snake_width_dif;
import utilz.LoadSave;
import utilz.SoundPlayer;



public class EnemyManager {
    private Playing playing;
    private BufferedImage[][] snakeArr;
    private ArrayList<Snake>Snakes=new ArrayList<>();
    private BufferedImage fireball;
    private ArrayList<Fireball>fireballs=new ArrayList<>();
    public EnemyManager(Playing playing){
        this.playing=playing;
        loadEnemyImgs();
        addEnemies();
    }

  public void draw(Graphics g,int xLvlOffset){
    drawsnakes(g,xLvlOffset);
    for(Fireball f: fireballs){
        f.draw(g, xLvlOffset);
    }
   }

    private void loadEnemyImgs() {
        snakeArr=new BufferedImage[8][12];
        BufferedImage temp=LoadSave.GetSpriteAtlas(LoadSave.snakeImage);
        for(int j=0;j<8;j++)
            for(int i=0;i<12;i++)
                snakeArr[j][i]=temp.getSubimage(i*snake_width_dif,j*snake_height_dif,snake_width_dif ,snake_height_dif);
        
       fireball = LoadSave.GetFireballImage();

    }
    

    public void update(int[][] lvlData, Player player){
        for (Snake c:Snakes)
        {if(c.isActive() || c.getEnemyState() == dead){
         c.update(lvlData); 
        

        if(c.isActive() && c.getHitbox().intersects(player.getHitbox())){
            if(System.currentTimeMillis()-c.getLastBiteTime()>1000){
                 SoundPlayer.playSound("hit.wav");
                player.reduceHealth(1);
                c.setLastBiteTime(System.currentTimeMillis());
                System.out.println("player DAmaged");
            }
        }
        }
    }
        for(Fireball f: fireballs){
            if(f.isActive()){
            f.update(lvlData);
            
            if(f.getHitbox().intersects(player.getHitbox())){
                player.reduceHealth(1);
                f.setActive(false);
            }
        }
    
   }
  }

private void drawsnakes(Graphics g, int xLvlOffset) {
    for (Snake c : Snakes) {
       
        if (!c.isActive()) continue;

        BufferedImage img;

          
        if (c.getEnemyState() == dead) {
            int maxIndex = GetSpriteAmount(snake, dead) - 1;
            img = snakeArr[dead][Math.min(c.getAniIndex(), maxIndex)];
        } else {
            img = snakeArr[c.getEnemyState()][c.getAniIndex()];
        }

        int drawX = (int) c.getHitbox().x - xLvlOffset;
        int drawY = (int) c.getHitbox().y;

        g.drawImage(img, drawX, drawY, snake_width, snake_height, null);
    }
}

    public void checkSnakePlayerCollision(Rectangle2D.Float playerHitbox,Player player){
            for(Snake s: Snakes){
                if(s.isActive()&& s.getHitbox().intersects(playerHitbox)){
                    player.reduceHealth(1);
                    System.out.println("snake bit player");
                    break;
                }
            }
                }
   
    public void hitNearBySnake(Rectangle2D.Float playerHitbox,Playing playing){
        for(Snake s :Snakes){
            if(s.isActive() && s.getHitbox().intersects(playerHitbox)){
                s.hurt(50);
                System.out.println("snake hit");
                
                if(!s.isActive()){
                    playing.increasePlayerScore(10);
                }
                break;
            }
        }
    }

    private void addEnemies() {
        
 for(Snake s :LoadSave.GetSnakes()){
     float x=s.getHitbox().x;
     float y=s.getHitbox().y;
   Snakes.add(new Snake(x,y,playing));
 }

    }

   
  
    }

