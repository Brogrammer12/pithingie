package Main;
import javax.swing.JPanel;

import Entities.player;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
public class threadBoi extends JPanel implements Runnable{
Thread thread;
public int FPS=60;
 public final int ogTileSize=16;
public final int scale=3;
public final int resTileSize=ogTileSize*scale;
public final int maxScreenHoriz=20;
public final int maxScreenVert=12;
public final int screenWidth=resTileSize*maxScreenHoriz;
public final int screenHeight=resTileSize*maxScreenVert;
player p1=new player(this);
public threadBoi() {
    this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
}
    @Override
    public void run() {
         double drawInterval=1000000000/FPS;
        double nextDrawTime=System.nanoTime()+drawInterval;
        while (thread!=null) {
            update();
            repaint();
            try {
                double remainingTime=nextDrawTime-System.nanoTime();
                remainingTime/=1000000;
                if(remainingTime<0) {
                    remainingTime=0;
                }
                Thread.sleep((long) remainingTime);
                nextDrawTime+=drawInterval;
            } catch (InterruptedException e) {
                
                e.printStackTrace();
            }
            
        }
    }
    public void startGameThread() {
        thread=new Thread(this);
        thread.start();
        this.requestFocusInWindow();
    }
    public void update() {

    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2=(Graphics2D)g;
        p1.draw(g2);
    }

}
