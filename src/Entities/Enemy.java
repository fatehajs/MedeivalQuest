package Entities;

import java.awt.geom.Rectangle2D;
  import static utilz.Constants.EnemyConstants.*;
public abstract class Enemy extends Entity {
    private int aniIndex, enemyState,enemyType;
    private int aniTick,aniSpeed=5;
    private boolean active=true;
            
    public Enemy(float x, float y,int width,int height,int enemyType){
        super(x,y,width,height);
        this.enemyType=enemyType;
        iniHitbox(x,y,width,height);
    }
     protected void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            int maxFrames=GetSpriteAmount(enemyType,enemyState);
            if (aniIndex >= maxFrames) {
                aniIndex = 0;
            if(enemyState==hit){
                changeState(idle);
            }else if(enemyState==dead){
                aniIndex=maxFrames-1;
            }
            }
        }
    }
    
    public void update(int[][] lvlData){
       // updateMove(lvlData);
        updateAnimationTick();
    } 
    public void updateMove(int[][] lvlData){
         
    }
    protected void changeState(int newstate){
        if(this.enemyState!= newstate){
          this.  enemyState=newstate;
        
        aniTick=0;
        aniIndex=0;
        }
    }
    public void hurt(int damage){
        if(enemyState!=dead)
        changeState(hit);
    }
    public int getAniIndex(){
        return aniIndex;
    }
    
    public int getEnemyState(){
        return enemyState;
    }
    protected void iniHitbox(float x, float y, int width, int height) {
        hitbox=new Rectangle2D.Float(x,y,width,height);
    }
    protected void resetAniTick() {
    aniTick = 0;
    aniIndex = 0;
}
public boolean isActive() {
        return active;
    }
public void setActive(boolean active) {
    this.active = active;
}
}
