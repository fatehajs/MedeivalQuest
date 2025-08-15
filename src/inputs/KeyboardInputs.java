package inputs;

import Entities.Player;
import Main.GamePanel;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import states.Gamestate;
import static states.Gamestate.Menu;
import static states.Gamestate.Playing;

import static utilz.Constants.Directions.*;

public class KeyboardInputs implements KeyListener {
    private GamePanel gamepanel;

    public KeyboardInputs(GamePanel gamepanel) {
        this.gamepanel = gamepanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(Gamestate.state){
           case Menu:
               gamepanel.getGame().getMenu().keyPressed(e);
               break;
           case Playing:
               gamepanel.getGame().getPlaying().keyPressed(e);
               break;
           default:
               break;
       } 
    }

    @Override
    public void keyReleased(KeyEvent e) {
       switch(Gamestate.state){
           case Menu:
               gamepanel.getGame().getMenu().keyReleased(e);
               break;
           case Playing:
               gamepanel.getGame().getPlaying().keyReleased(e);
               break;
           default:
               break;
       }
        }

       
}
