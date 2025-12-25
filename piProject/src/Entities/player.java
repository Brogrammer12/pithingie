package Entities;

import java.awt.Color;
import java.awt.Graphics2D;

import Main.threadBoi;

public class player extends Entity{
    threadBoi em;
    public player(threadBoi em) {
        this.em=em;
    }
    public void update() {

    }
    public void draw(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.fillRect(em.screenWidth/2, em.screenHeight/2, 300, 200);
    }
}
