package Entities;
import Main.Game;
import java.awt.geom.Rectangle2D;
import static utilz.Methods.CanMoveHere;
import states.Playing;
import static utilz.Constants.EnemyConstants.*;
public class Snake extends Enemy {
   private int health=100;
    
    private Playing playing;
    
    private long lastBiteTime=0;
    
    
    public Snake (float x, float y){
        super(x,y,snake_width,snake_height,snake);
        iniHitBox(x,y,(int)(22*Game.scale),(int)(19*Game.scale));
        
    }
    public Snake(float x, float y, Playing playing) {
    this(x, y); 
    this.playing = playing;
}
    
   

 @Override
  public void update(int[][] lvlData) {
        updateAnimationTick();
        updateMove(lvlData);
    }

@Override
public void updateMove(int[][] lvlData) {
    if (getEnemyState() == dead) {
        // Only animate dead frames
        updateAnimationTick();
        if (getAniIndex() >= GetSpriteAmount(snake, dead) - 1) {
            setActive(false);
        }
        return;
    }

    if (getEnemyState() == hit) {
        // Animate hit and do nothing else
        updateAnimationTick();
        if (getAniIndex() >= GetSpriteAmount(snake, hit) - 1) {
            changeState(idle); // Go back to idle or running after hit animation
        }
        return;
    }

    
}




   

    public void hurt(int damage){
    if(!isActive())
        return;
    health-=damage;
    if(health<=0){
        if(getEnemyState()!=dead){
        changeState(dead);
        System.out.println("snake dying");}
    }else{
        changeState(hit);
        System.out.println("snake hit");
    }
}

    

public Rectangle2D.Float getHitbox() {
    return hitbox;
}
public long getLastBiteTime(){
    return lastBiteTime;
}
public void setLastBiteTime(long t){
    lastBiteTime=t;
}   

   
}
