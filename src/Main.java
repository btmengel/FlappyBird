import javax.swing.JFrame;

/**
 * Main.java
 * ---------
 * This is the STARTING POINT of the program. Every Java application needs
 * exactly one class with a "main" method - that's the method the computer
 * runs first when you launch the program.
 *
 * All this class does is:
 *   1. Create a window (a JFrame)
 *   2. Put our game panel (GamePanel) inside that window
 *   3. Make the window visible
 *
 * Think of JFrame as the physical picture frame, and GamePanel as the
 * picture/canvas we hang inside it. GamePanel is where ALL of the actual
 * drawing and game logic happens.
 */
public class Main {

    public static void main(String[] args) {
        // JFrame represents the actual window on your screen (the title
        // bar, the border, the close button, etc.)

        // QUESTION 1:
        // Create the game window. Its title should be:
        // "Flappy Bird - BCA26"
        JFrame window = new JFrame(____________________________);

        // Create our custom panel. This is a JPanel subclass where we
        // will draw the bird, pipes, background, and score, and where
        // we'll listen for key presses.
        GamePanel gamePanel = new GamePanel();

        // Add the game panel to the window's content area.
        window.add(gamePanel);

        // pack() resizes the window to exactly fit the preferred size
        // that GamePanel reports (see GamePanel's constructor).
        window.pack();

        // Center the window on the screen.
        window.setLocationRelativeTo(null);

        // Stop the whole program when the window's close button is clicked.
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Don't let the student accidentally resize the window and break
        // the game's coordinate math - keep it simple for now.
        window.setResizable(false);

        // Finally, show the window.

        // QUESTION 2:
        // What Boolean value makes the window appear?
        window.setVisible(________);

        // GamePanel needs keyboard focus to detect key presses (like the
        // space bar to jump). We request that focus here, after the
        // window is visible.
        gamePanel.requestFocusInWindow();
    }
}
