package Entities;

import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import states.Playing;
import utilz.LoadSave;

public class FireballManager {
    private Playing playing;
    private ArrayList<Fireball> fireballs = new ArrayList<>();

    public FireballManager(Playing playing) {
        this.playing = playing;
        loadFireballs();
    }

    private void loadFireballs() {
        fireballs = LoadSave.GetFireballs(playing);
    }

    public void update(int[][] lvlData) {
        for (Fireball f : fireballs) {
            if (f.isActive()) {
                f.updateMove(lvlData);
                checkCollisionWithPlayer(f);
            }
        }
    }

    public void draw(Graphics g, int xLvlOffset) {
        for (Fireball f : fireballs) {
            f.draw(g, xLvlOffset);
        }
    }

    private void checkCollisionWithPlayer(Fireball f) {
        Rectangle2D.Float playerHitBox = playing.getPlayer().getHitbox();
        if (f.getHitbox().intersects(playerHitBox)) {
            playing.increasePlayerScore(-10);
            f.setActive(false); 
            if(playing.getPlayer().isDead()){
                playing.setGameOver(true);
            }
        }
    }
}

