import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 * Bird.java
 * ---------
 * This class represents the player-controlled bird.
 *
 * In games, it's good practice to give every meaningful "thing" on screen
 * (the player, an enemy, an obstacle) its own class. That class is
 * responsible for:
 *   - knowing its own position
 *   - knowing how to update itself each frame (physics/movement)
 *   - knowing how to draw itself
 *
 * This keeps GamePanel (the "conductor" of the game) from becoming a giant,
 * messy file full of unrelated logic.
 *
 * NOTE FOR STUDENTS: This bird is drawn using simple shapes (a circle for
 * the body, a triangle for the beak, a small circle for the eye) instead of
 * an image file. That means the game runs immediately with zero setup -
 * no missing image errors! Once you're comfortable with the code, check the
 * "graphics" folder and the README for how to swap in the provided
 * bird.png sprite image instead.
 */
public class Bird {

    // Fixed horizontal position - the bird never moves left/right.
    // Instead, the WORLD (the pipes) moves left, which creates the
    // illusion that the bird is flying forward.
    private final int x;

    // Vertical position (top-left corner of the bird's bounding box).
    private double y;

    // How many pixels wide/tall the bird's body is - used for both
    // drawing and collision detection.
    private final int size;

    // Current vertical speed. Positive = falling, negative = rising.
    private double velocity;

    // How strongly gravity pulls the bird down each frame.
    private final double gravity;

    // How much upward speed a single jump gives the bird.
    private final double jumpStrength;

    /**
     * Creates a new Bird.
     *
     * @param x            fixed horizontal screen position
     * @param startY       starting vertical position
     * @param size         width/height of the bird's bounding box in pixels
     * @param gravity      downward acceleration applied every frame
     * @param jumpStrength upward velocity applied when the bird jumps
     */
    public Bird(int x, double startY, int size, double gravity, double jumpStrength) {
        this.x = x;
        this.y = startY;
        this.size = size;
        this.gravity = gravity;
        this.jumpStrength = jumpStrength;

        // QUESTION 3:
        // The bird should start without moving up or down.
        // What should its velocity be?
        this.velocity = ________;
    }

    /**
     * Called once per frame. This is where the bird's simple physics
     * simulation lives: gravity constantly speeds up the fall, and the
     * bird's position is updated based on its current velocity.
     */
    public void update() {

        // QUESTION 4:
        // Gravity should increase the bird's downward speed.
       // Complete the statement.
       velocity ______ gravity;  // gravity accelerates the bird downward
        
        // QUESTION 5:
        // Change the bird's vertical position using its velocity.
        y += __________;        // move the bird based on its speed
    }

    /**
     * Called when the player presses the jump key (space bar).
     * Instead of teleporting upward, we simply set the velocity to a
     * negative (upward) value. Gravity will then naturally slow the
     * bird down and pull it back into a fall - this gives the classic
     * "flappy" arc motion instead of a robotic instant-jump.
     */
    public void jump() {
        
        // QUESTION 6:
        // In this game, positive values move down.
        // Should jumping use positive or negative jumpStrength?
        velocity = ______________;
    }

    /**
     * Draws the bird using basic 2D shapes.
     * Graphics2D is Java's drawing toolkit - you tell it a color, then
     * ask it to fill/draw a shape at a given position.
     */
    public void draw(Graphics2D g) {
        int drawY = (int) y;

        // Body (a yellow circle)
        g.setColor(new Color(255, 213, 0));
        g.fillOval(x, drawY, size, size);
        g.setColor(new Color(200, 150, 0));
        g.drawOval(x, drawY, size, size);

        // Eye (small white circle with a black pupil)
        int eyeSize = size / 4;
        g.setColor(Color.WHITE);
        g.fillOval(x + size - eyeSize - 2, drawY + size / 4, eyeSize, eyeSize);
        g.setColor(Color.BLACK);
        g.fillOval(x + size - eyeSize + 1, drawY + size / 4 + 2, eyeSize / 2, eyeSize / 2);

        // Beak (an orange triangle)
        g.setColor(new Color(255, 140, 0));
        int[] beakX = { x + size - 4, x + size + 12, x + size - 4 };
        int[] beakY = { drawY + size / 2 - 6, drawY + size / 2, drawY + size / 2 + 6 };
        g.fillPolygon(beakX, beakY, 3);
    }

    /**
     * Returns a Rectangle representing the bird's current bounding box.
     * Rectangles have a handy built-in method, intersects(), which makes
     * collision detection with the pipes very simple (see GamePanel).
     */
    public Rectangle getBounds() {
        return new Rectangle(x, (int) y, size, size);
    }

    // --- Simple getters used by GamePanel for boundary/collision checks ---

    public double getY() {
        return y;
    }

    public int getSize() {
        return size;
    }

    /**
     * Resets the bird back to a starting position with zero velocity.
     * Used when the player restarts the game.
     */
    public void reset(double startY) {
        this.y = startY;
        this.velocity = 0;
    }
}
