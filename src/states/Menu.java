package states;

import Main.Game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Menu extends State implements NewInterface{
    private BufferedImage backgroundImg;
  public Menu(Game game){
      super(game);
      loadBackground();
  }
  private void loadBackground(){
      try{
          backgroundImg=ImageIO.read(getClass().getResourceAsStream("/res/menu.png")); 
      }catch(IOException e){
          e.printStackTrace();
      }
  } 
    @Override
    public void update() {
    }
    @Override
    public void draw(Graphics g) {
      if(backgroundImg!=null){
          g.drawImage(backgroundImg,0,0,Game.gameWidth,Game.gameHeight,null);
      }
    
 
    
    g.setColor(Color.black);
    g.setFont(new Font("Old English Text MT", Font.BOLD, 65));
    String title = "Medieval Quest";
    int titleWidth = g.getFontMetrics().stringWidth(title);
    g.drawString(title, (Game.gameWidth - titleWidth) / 2, 350);

    
    g.setFont(new Font("Arial", Font.PLAIN, 20));
    String startMsg = "Press ENTER to Start";
    int msgWidth = g.getFontMetrics().stringWidth(startMsg);
    g.drawString(startMsg, (Game.gameWidth - msgWidth) / 2, 400);
}

    

    @Override
    public void mouseClicked(MouseEvent e) {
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
        System .out.println("key pressed in menu:"+e.getKeyCode());
        if(e.getKeyCode()==KeyEvent.VK_ENTER)
            Gamestate.state=Gamestate.Playing;
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

   
    
}