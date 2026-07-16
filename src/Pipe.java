import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 * Pipe.java
 * ---------
 * Represents ONE obstacle: a top pipe and a bottom pipe with a gap between
 * them that the bird must fly through.
 *
 * Just like Bird, this class only knows about itself - its own position,
 * how to move, and how to draw. GamePanel is responsible for creating many
 * Pipe objects over time and removing them once they scroll off-screen.
 */
public class Pipe {

    private double x;                 // horizontal position (moves left every frame)
    private final int width;          // how wide the pipe body is
    private final int gapY;           // top y-coordinate of the gap the bird flies through
    private final int gapHeight;      // how tall the gap is
    private final int panelHeight;    // total height of the game panel (needed to know where the bottom pipe ends)
    private final double speed;       // how many pixels the pipe moves left each frame

    private boolean scored = false;   // tracks whether this pipe has already awarded the player a point

    public Pipe(double x, int width, int gapY, int gapHeight, int panelHeight, double speed) {
        this.x = x;
        this.width = width;
        this.gapY = gapY;
        this.gapHeight = gapHeight;
        this.panelHeight = panelHeight;
        this.speed = speed;
    }

    /** Moves the pipe to the left. Called once per frame. */
    public void update() {
        
        // QUESTION 7:
        // Pipes must move toward the LEFT.
        // Complete the movement statement.
        x ______ speed;
    }

    /** Draws the top pipe and bottom pipe as simple green rectangles. */
    public void draw(Graphics2D g) {
        Color pipeGreen = new Color(70, 170, 70);
        Color pipeGreenDark = new Color(40, 120, 40);

        // --- Top pipe: spans from the top of the screen down to the gap ---
        g.setColor(pipeGreen);
        g.fillRect((int) x, 0, width, gapY);
        g.setColor(pipeGreenDark);
        g.drawRect((int) x, 0, width, gapY);
        // A slightly wider "lip" at the pipe's opening, just like the real game
        g.setColor(pipeGreen);
        g.fillRect((int) x - 4, gapY - 24, width + 8, 24);
        g.setColor(pipeGreenDark);
        g.drawRect((int) x - 4, gapY - 24, width + 8, 24);

        // --- Bottom pipe: spans from the bottom of the gap to the floor ---
        int bottomY = gapY + gapHeight;
        int bottomHeight = panelHeight - bottomY;
        g.setColor(pipeGreen);
        g.fillRect((int) x, bottomY, width, bottomHeight);
        g.setColor(pipeGreenDark);
        g.drawRect((int) x, bottomY, width, bottomHeight);
        g.setColor(pipeGreen);
        g.fillRect((int) x - 4, bottomY, width + 8, 24);
        g.setColor(pipeGreenDark);
        g.drawRect((int) x - 4, bottomY, width + 8, 24);
    }

    /** Bounding box for the top pipe, used for collision detection. */
    public Rectangle getTopBounds() {
        return new Rectangle((int) x, 0, width, gapY);
    }

    /** Bounding box for the bottom pipe, used for collision detection. */
    public Rectangle getBottomBounds() {
        int bottomY = gapY + gapHeight;
        return new Rectangle((int) x, bottomY, width, panelHeight - bottomY);
    }

    /** True once the pipe has scrolled completely off the left edge of the screen. */

    //BONUS QUESTION 1 - Detecting an off-screen pipe
    public boolean isOffScreen() {
    // The pipe is gone when its right edge is left of position zero.
    return __________________;
    }

    public double getX() {
        return x;
    }

    public int getWidth() {
        return width;
    }

    public boolean isScored() {
        return scored;
    }

    public void markScored() {
        scored = true;
    }
}
