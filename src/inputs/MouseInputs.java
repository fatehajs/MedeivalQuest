package inputs;

import Main.GamePanel;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import states.Gamestate;


public class MouseInputs implements MouseListener, MouseMotionListener{
    private GamePanel gamepanel;
    public MouseInputs(GamePanel gamepanel){
      this.gamepanel=gamepanel;
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        switch(Gamestate.state){
            case Menu:
                gamepanel.getGame().getMenu().mouseClicked(e);
                break;
            case Playing:
                gamepanel.getGame().getPlaying().mouseClicked(e);
                break;
            default:
                break;
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }
}     

   