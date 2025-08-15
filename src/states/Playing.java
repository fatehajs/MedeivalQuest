package states;

import Entities.EnemyManager;
import Entities.FireballManager;
import Entities.Player;
import Entities.TreasureManager;
import Main.Game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import levels.TileManager;
import utilz.LoadSave;
import utilz.SoundPlayer;

public class Playing extends State implements NewInterface{
     private Player player;
     private TreasureManager treasuremanager;
     private TileManager tileManager;
     private EnemyManager enemyManager;
     private int xLvlOffset;
     private int leftBorder=(int)(0.2*Game.gameWidth);
     private int rightBorder=(int)(0.8*Game.gameWidth);
     private int lvlTilesWide=LoadSave.GetLevelData()[0].length;
     private int visibleTiles=lvlTilesWide - Game.tilesInWidth;
     private int visibleLvl=visibleTiles*Game.tilesSize;
     private BufferedImage bgImg;
    private BufferedImage heartImg;
    private boolean gameOver=false;
   private boolean questCompleted=false;
    private FireballManager fireballmanager;
     public Playing(Game game) {
    super(game);
 fireballmanager=new FireballManager(this);
 SoundPlayer.playLoopedSound("medi.wav");

    try {
        initialClasses();
    } catch (Exception e) {
        System.out.println("Error in initialClasses: " + e.getMessage());
        e.printStackTrace();
    }
    try{
        heartImg=LoadSave.GetSpriteAtlas(LoadSave.heart);
    }catch(Exception e){
        System.out.println("Error heart image");
    }

    try {
        bgImg = LoadSave.GetSpriteAtlas(LoadSave.playingBg);
        if (bgImg == null) {
            System.out.println("bg is null");
        } else {
            System.out.println("bg loaded");
        }
    } catch (Exception e) {
        System.out.println("Error loading bgImg: " + e.getMessage());
        e.printStackTrace();
    }
}

     
      private void initialClasses() {
        tileManager =new TileManager(game);
        enemyManager=new EnemyManager(this);
        treasuremanager=new TreasureManager(this);
        player=new Player(200,200,75,75);
     //  player = new Player(200,200,(int)(64*Game.scale),(int)(40*Game.scale));
       
      player.loadLvlData(tileManager.getCurrentLevel().getLevelData());


    }
      public void  windowFocusLost(){
        player.resetDirInt();
}
public Player getPlayer(){
        return player;
}

    @Override
    public void update() {
         if(questCompleted || gameOver)
          return;
       tileManager.update();
       player.update();
       checkQuestCompleted();
       checkCloseToBorder();
      
       enemyManager.update(tileManager.getCurrentLevel().getLevelData(),player);
       if(player.isAttacking()){
           enemyManager.hitNearBySnake(player.getHitbox(),this);
           player.setAttacking(false);
       }
       if(player.isDead()){
          
           gameOver=true;
           
           //System.out.println("player died.game over");
           //showGameOverPop();
       }
       treasuremanager.update();
       treasuremanager.checkPlayerCollision(player.getHitbox());
       fireballmanager.update(tileManager.getCurrentLevel().getLevelData());
       

    }
        

    @Override
    public void draw(Graphics g) {
        g.drawImage(bgImg, 0, 0,Game.gameWidth,Game.gameHeight,null);
        tileManager.draw(g,xLvlOffset);
        player.render(g,xLvlOffset);
        enemyManager.draw(g, xLvlOffset);
        fireballmanager.draw(g, xLvlOffset);
        treasuremanager.draw(g,xLvlOffset);
        drawHealth(g);
        drawScore(g);
        if(questCompleted){
                g.setColor(Color.YELLOW);
                g.setFont(new Font ("Old English Text MT",Font.BOLD,48));
                g.drawString("Quest Completed",400,350);
                
            }else if(gameOver){
                g.setColor(Color.RED);
                g.setFont(new Font("Arial",Font.BOLD,38));
                g.drawString("Game Over!", 500, 350);
            }
    }
    // private void loadFireballs(){
        // fireballs=LoadSave.GetFireballs(this);
    // }   

    @Override
    public void mouseClicked(MouseEvent e) {
     if(e.getButton()==MouseEvent.BUTTON1)
         player.setAttacking(true);
     }
    

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
//Player player = gamePanel.getGame().getPlayer();

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                player.setLeft(true);
                break;
            case KeyEvent.VK_RIGHT:
                player.setRight(true);
                break;
            case KeyEvent.VK_UP:
                player.setUp(true);
                break;
            case KeyEvent.VK_DOWN:
                player.setDown(true);
                break;
            case KeyEvent.VK_SPACE:
                player.setAttacking(true);
                break;
            case KeyEvent.VK_BACK_SPACE:
                Gamestate.state=Gamestate.Menu;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
       //  Player player = gamePanel.getGame().getPlayer();

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                player.setLeft(false);
                break;
            case KeyEvent.VK_RIGHT:
                player.setRight(false);
                break;
            case KeyEvent.VK_UP:
                player.setUp(false);
                break;
            case KeyEvent.VK_DOWN:
                player.setDown(false);
                break;
           // case KeyEvent.VK_A:
               // player.setAttacking(false);
               // break;
    }

}

    private void checkCloseToBorder() {
        int playerX=(int)player.getHitbox().x;
        int diff=playerX-xLvlOffset;
        
        if(diff> rightBorder)
        xLvlOffset+=diff-rightBorder; 
        else if(diff<leftBorder)
            xLvlOffset+=diff - leftBorder;
        
        if(xLvlOffset> visibleLvl)
            xLvlOffset=visibleLvl;
        else if(xLvlOffset<0)
            xLvlOffset=0;
    }
   
   public void increasePlayerScore(int points){
       int newScore=player.getScore()+points;
       if(newScore<0)
           newScore=0;
       player.setScore(newScore);
       if(newScore==0)
       {setGameOver(true);}
      
     
       
   }

   private void drawScore(Graphics g) {
    g.setColor(new Color(0, 0, 0, 150)); 
    
    g.fillRoundRect(20, 25, 150, 40, 15, 15); 

    g.setColor(Color.YELLOW);
    g.setFont(g.getFont().deriveFont(18f));
   // g.drawString("Health: "+player.getHealth(), 50, 50);
    g.drawString("Score: " + game.getPlaying().getPlayer().getScore(), 35, 45);
}

    public EnemyManager getEnemyManager() {
    return enemyManager;
}
private void drawHealth(Graphics g){
    int x=Game.gameWidth-150;
    int y=20;
    for(int i=0;i<player.getHealth();i++){
        g.drawImage(heartImg,x+i*40,y,32,32,null);
        
    }
}
//private void showGameOverPop(){
//    javax.swing.SwingUtilities.invokeLater(()->{
//    javax.swing.JOptionPane.showMessageDialog(null,"GAME OVER!","GAME OVER",javax.swing.JOptionPane.INFORMATION_MESSAGE);
//    System.exit(0);
//});
//}
public void setGameOver(boolean gameOver){
    this.gameOver=gameOver;
    
}
public boolean isGameOver(){
  
    return gameOver;
}

private void checkQuestCompleted() {
    int[][] levelData = LoadSave.GetLevelData();
    int lastTileCol = levelData[0].length - 1;
    int endX = lastTileCol * Game.tilesSize;

    
    if (!questCompleted && player.getHitbox().x >= endX - Game.tilesSize) {
        questCompleted = true;
    }
    //System.out.println("Player X: " + player.getHitbox().x + " | EndX: " + endX);

}

    }



