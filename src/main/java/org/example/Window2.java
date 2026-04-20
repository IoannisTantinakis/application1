package org.example;



import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Window2 {
    public static void main(String[] args) {
        showWindow();
    }

    public static void showWindow() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("second window");
            frame.setSize(800, 1000);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

