
package Main;
import java.awt.Dimension;
import java.awt.Graphics;
import inputs.KeyboardInputs;
import inputs.MouseInputs;

import javax.swing.JPanel;

import static Main.Game.gameHeight;
import static Main.Game.gameWidth;
import java.awt.Color;
import java.awt.Font;
import states.Playing;


public class GamePanel extends JPanel {

    public int tileSize;
    private MouseInputs mouseInputs;
    private Game game;




    public GamePanel(Game game){
       mouseInputs=new MouseInputs(this);
        this.game=game;
       setPanelSize();
       addKeyListener(new KeyboardInputs(this) );
       addMouseListener(mouseInputs);
       addMouseMotionListener(mouseInputs);

    }
    public void setPanelSize(){
        Dimension size= new Dimension(gameWidth,gameHeight);
        setPreferredSize(size);
        System.out.println("size: " +gameWidth+" :"+gameHeight);
    }
    public void updateGame(){

    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        game.render(g);
        
       
    }

    @Override
    public boolean isFocusable(){
        return true;
    }
    public Game getGame(){
        return game;
    }
}
