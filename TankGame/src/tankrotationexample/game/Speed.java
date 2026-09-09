package tankrotationexample.game;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Speed extends GameObject {

    float x, y;
    BufferedImage img;
    private Rectangle hitBox;

    Speed (float x, float y, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
    }

    public void drawImage(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(this.img, (int)x, (int)y, null);
    }

    @Override
    public Rectangle getHitBox() {
        return null;
    }

    @Override
    public void collides(GameObject obj2) {

    }
}



