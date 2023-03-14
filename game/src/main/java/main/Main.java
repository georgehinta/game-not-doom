package main;
import javax.swing.JFrame;
public class Main {
    // Main Method, uses JFrame as window
    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Tower Unlock");
        // Call GamePanel to set up screen
        Screen gamePanel = new Screen();
        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setUpGame();
        gamePanel.startGameThread();


    }
}