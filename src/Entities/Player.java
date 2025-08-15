package Entities;
import Main.Game;
import inputs.MouseInputs;
import utilz.LoadSave;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import static utilz.Constants.PlayerConstants.*;
import static utilz.Methods.CanMoveHere;
import utilz.SoundPlayer;

public class Player extends Entity{
    private BufferedImage img;
    private BufferedImage[][] animations ;
    private int aniTick,aniIndex,aniSpeed=9;
    private int playerAction=IDLE;
    private int playerDir=-1;
    private boolean moving=false;
    private boolean attacking=false;
    private MouseInputs mouseinputs;
    private int[][] lvlData;
    private float xDrawoffset=15*Game.scale;
    private float yDrawoffset=18*Game.scale;
    private boolean facing=true;
    private float playerSpeed=3.0f;
    private int health=3;
    private int score=0;
    private boolean left, right, up, down;

    public void setLeft(boolean left) { this.left = left; }
    public void setRight(boolean right) { this.right = right; }
    public void setUp(boolean up) { this.up = up; }
    public void setDown(boolean down) { this.down = down; }


        public Player (float x, float y, int width,int height){
            super(x,y,width,height);
            
           // importImg();
            loadAnimation();
            iniHitBox(x,y,20*Game.scale,28*Game.scale);
        }

//        public void render(Graphics g,int lvloffset){
//            g.drawImage( animations[playerAction][aniIndex],(int)(hitbox.x-xDrawoffset)-lvloffset,(int)(hitbox.y-yDrawoffset),width,height,null);
//           // drawhitbox(g,lvloffset);
//        }
public void render(Graphics g, int lvlOffset) {
    int drawX = (int) (hitbox.x - xDrawoffset) - lvlOffset;
    int drawY = (int) (hitbox.y - yDrawoffset);

    if (facing) {
        // Normal draw
        g.drawImage(animations[playerAction][aniIndex], drawX, drawY, width, height, null);
    } else {
        // Flip horizontally
        g.drawImage(animations[playerAction][aniIndex], drawX + width, drawY, -width, height, null);
    }

    // Optional: drawhitbox(g, lvlOffset);
}

       public void setDirection(int direction){
       this.playerDir=direction;
       moving =true;
       }

       public void setMoving(boolean moving){
        this.moving=moving;
       }


    public void resetDirInt(){
            playerDir=-1;
            moving=false;
    }
  public void setAttacking(boolean attacking){
            this.attacking=attacking;
  }


private void loadAnimation() {
            BufferedImage img= LoadSave.GetSpriteAtlas(LoadSave.PLAYER_ATLAS);
    if (img == null) {
        System.err.println("Image not loaded!");
        return;
    }

    int columns = 10; 
    int rows = 8;    
    int padding = 0; 

    
    int frameWidth = (img.getWidth() - (columns - 1) * padding) / columns;
    int frameHeight = (img.getHeight() - (rows - 1) * padding) / rows;

    System.out.printf("Sprite Sheet: %dx%d | Frames: %dx%dn",
            img.getWidth(), img.getHeight(), frameWidth, frameHeight);

    animations = new BufferedImage[rows][columns];
    for (int col = 0; col < columns; col++) {
        for (int row = 0; row < rows; row++) {
            int x = col * (frameWidth + padding);
            int y = row * (frameHeight + padding);

            animations[row][col] = img.getSubimage(x, y, frameWidth, frameHeight);

            
            System.out.printf("Frame [%d][%d] at (%d,%d) size %dx%dn", col, row, x, y, frameWidth, frameHeight);
        }
    }
}
public void loadLvlData(int[][] lvlData){
    this.lvlData=lvlData;
}
    public void update(){
        setAnimation();
        updateAnimationTick();
         updatePos();
        

    }



    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= getSpriteAmount(playerAction)) {
                aniIndex = 0;
            attacking=false;
            }
        }
    }
    private void setAnimation() {
            int startAni=playerAction;
            
        if (attacking)
            playerAction=ATTACK;
        else if(moving)
            playerAction=RUNNING;

        else
           playerAction=IDLE;
        
    if(startAni!=playerAction)
        resetAnitick();
    }

    private void resetAnitick() {
          aniTick=0;
          aniIndex=0;
    }

    private void updatePos() {
    moving = false;
    if(!left && !right && !up && !down)
        return;
    float xSpeed=0,ySpeed=0;
    if(left && !right){
        xSpeed=-playerSpeed;
    facing=true;}
    else if(right && !left){
        xSpeed=playerSpeed;
    facing=false;}
    if(xSpeed<0)
        facing=true;
    else if(xSpeed>0)
        facing=false;
     if(up && !down)
        ySpeed=-playerSpeed;
    else if(down && !up)
        ySpeed=playerSpeed;
    


    if(CanMoveHere(hitbox.x+xSpeed,hitbox.y+ySpeed,hitbox.width,hitbox.height,lvlData)){
        hitbox.x+=xSpeed;
        hitbox.y+=ySpeed;
        moving=true;
    }
}

    public boolean isAttacking() {
        return attacking;}
   public void reduceHealth(int damage){
       health-=damage;
       if(health<0)
           health=0;
       System.out.println("player health:"+health);
   }

public int getHealth(){
    return health;
}

public boolean isDead(){
    
    return health<=0;
    
    //return score<=0;
}

public void takeDamage(int amount){
    if(health>0)
       SoundPlayer.playSound("hit.wav");  
        health-= amount;
       
}
public int getScore() {
    return score;
}

public void setScore(int score) {
    this.score = score;
}

}
