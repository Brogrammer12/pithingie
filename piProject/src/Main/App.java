package Main;
import javax.swing.JFrame;

public class App {
    public static void main(String[] args) {
        JFrame window=new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
        window.setResizable(false);
        window.setTitle("piProject");
        threadBoi window2=new threadBoi();
        window.add(window2);
        window.pack();
        window.setLocationRelativeTo(null);
        window2.startGameThread();
    }
}
