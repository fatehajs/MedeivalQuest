package Main;
import java.awt.Graphics;
import states.Gamestate;
import states.Menu;
import states.Playing;

public class Game implements Runnable {
   
    public final static int tileDefaultSize=32;
    public final static float scale=1.5f ;
    public final static int tilesSize=(int)  (tileDefaultSize * scale);
    public final static int tilesInWidth=25;
    public final static int tilesInHeight=14;
    public final static int gameWidth=tilesSize*tilesInWidth;
    public final static int gameHeight=tilesSize*tilesInHeight;
    private GameWindow gamewindow;
    private final GamePanel gamepanel ;
    private Thread gameThread;
    private final int FPS_SET=100;
    //private final int UPS_SET=180;
    private Playing playing;
    private Menu menu;
    
   
    public Game()
    { initialClasses();
      gamepanel=new GamePanel(this);
        gamewindow=new GameWindow(gamepanel);
        gamepanel.requestFocusInWindow();
       
       startGameLoop();
    }

    private void initialClasses() {
     menu=new Menu (this);
     playing=new Playing(this);
    }

    private void startGameLoop() {
       gameThread=new Thread(this);
     gameThread.start();
    }
    public void update(){
       
        
        switch(Gamestate.state){
            case Menu:
                menu.update();
             break;
            case Playing:
            playing.update();
            break;
            default:
                break;
        }
        
    }
    public void render(Graphics g){ 
        switch(Gamestate.state){
            case Menu:
                menu.draw(g);
             break;
            case Playing:
           playing.draw(g);
            break;
            default:
                break;
        }
       
    }
    
    @Override
    public void run(){
        int timePerFrame=1000/FPS_SET;
        long lastTime=System.currentTimeMillis();
    // i  didn't the update section to the gameloop. no way to catch up incase we fall behind due to lagg.epi 5
        while(true)
        {update();
            gamepanel.repaint();
            long currentTime=System.currentTimeMillis();
           // System.out.println("Frame update: "+ (currentTime -lastTime)+ "ms");
            lastTime=currentTime;

        try {
            Thread.sleep(timePerFrame);
        }catch(InterruptedException e){
            e.printStackTrace();}
        }
        }
public void  windowFocusLost(){
    if(Gamestate.state==Gamestate.Playing) {
        playing.getPlayer().resetDirInt();
    }   
}
public Menu getMenu(){
    return menu;
}
public Playing getPlaying(){
    return playing;
}
}
