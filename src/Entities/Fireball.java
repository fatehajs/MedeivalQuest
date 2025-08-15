package Entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import states.Playing;
import utilz.LoadSave;

public class Fireball extends Enemy {
    private BufferedImage img;
    private Playing playing;

    public Fireball(float x, float y, Playing playing) {
        super(x, y, 32, 32,999); 
        this.playing = playing;
        this.img = LoadSave.GetFireballImage();
        iniHitbox(x, y, 40, 40); 
        setActive(true);
    }

   @Override
public void updateMove(int[][] lvlData) {
    if (!isActive()) return;

    // Move toward player
    float playerX = playing.getPlayer().getHitbox().x;
    float playerY = playing.getPlayer().getHitbox().y;

    float dx = playerX - hitbox.x;
    float dy = playerY - hitbox.y;

    float dist = (float) Math.sqrt(dx * dx + dy * dy);
    if (dist != 0) {
        hitbox.x += 0.6f * (dx / dist);
        hitbox.y += 0.6f * (dy / dist);
    }

    
    if (hitbox.intersects(playing.getPlayer().getHitbox())) {
        playing.getPlayer().takeDamage(1); 
        setActive(false); 
    }
}


    public void draw(Graphics g, int xLvlOffset) {
        int fireballWidth=64;
        int fireballHeight=64;
        if (isActive()) {
            g.drawImage(img, (int) (hitbox.x - xLvlOffset), (int) hitbox.y, fireballWidth,fireballHeight, null);
        }
    }

    public void hurt(int dmg) {
        setActive(false);
    }
    
}
