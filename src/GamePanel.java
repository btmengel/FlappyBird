import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * GamePanel.java
 * --------------
 * This is the heart of the game. It is responsible for:
 *   1. THE GAME LOOP - a Swing Timer that fires ~60 times per second,
 *      calling update() and then repaint().
 *   2. GAME STATE - are we on the start screen, playing, or game over?
 *   3. INPUT - listening for the space bar (jump / start / restart).
 *   4. DRAWING - painting the background, pipes, bird, and score text.
 *
 * WHY A TIMER INSTEAD OF A while(true) LOOP?
 * The original tutorial this is based on used a manual while-loop running
 * on a background Thread. That works, but it's easy to get wrong (thread
 * safety, busy-waiting, etc.). Swing provides javax.swing.Timer, which is
 * built specifically for this: it repeatedly fires an event on the correct
 * thread (the "Event Dispatch Thread") so the GUI never freezes and we
 * never need to manage threads ourselves. This is simpler and safer for
 * beginners while teaching the exact same "update, then draw" game-loop
 * concept.
 */
public class GamePanel extends JPanel implements ActionListener {

    // ----- Screen / world constants -----
    private static final int PANEL_WIDTH = 480;
    private static final int PANEL_HEIGHT = 640;
    private static final int GROUND_HEIGHT = 80; // brown strip at the bottom

    // ----- Bird constants -----
    private static final int BIRD_SIZE = 34;
    private static final int BIRD_X = 90;
    private static final double GRAVITY = 0.5;
    private static final double JUMP_STRENGTH = 8.5;

    // ----- Pipe constants -----
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP_HEIGHT = 170;
    private static final double PIPE_SPEED = 3.0;
    private static final int FRAMES_BETWEEN_PIPES = 90; // spawn a new pipe every N frames (~1.5s at 60fps)

    // ----- Game loop -----
    private final Timer timer;
    private int frameCount = 0;

    // ----- Game objects -----
    private final Bird bird;
    private final ArrayList<Pipe> pipes = new ArrayList<>();
    private final Random random = new Random();

    // ----- Game state -----
    // An enum is a clean way to represent "one of a few named states".
    // It's much easier to read than juggling several true/false booleans.
    private enum State { START_SCREEN, PLAYING, GAME_OVER }
    private State state = State.START_SCREEN;

    private int score = 0;
    private int bestScore = 0;

    public GamePanel() {
        // Tell Swing how big this panel wants to be. Main.java calls
        // window.pack() which reads this value.
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setFocusable(true); // required so this panel can receive key events

        // Create the bird in the middle of the screen.
        bird = new Bird(BIRD_X, PANEL_HEIGHT / 2.0, BIRD_SIZE, GRAVITY, JUMP_STRENGTH);

        // KeyAdapter lets us override only the key event methods we care
        // about (keyPressed) without being forced to implement every
        // method of the full KeyListener interface.
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e.getKeyCode());
            }
        });

        // The Timer is our game loop. Every 16 milliseconds (~60 times a
        // second) it calls actionPerformed(...) below.
        timer = new Timer(16, this);
        timer.start();
    }

    /**
     * Handles a single key press. Space bar behaves differently depending
     * on the current game state:
     *   - START_SCREEN -> begin playing
     *   - PLAYING      -> make the bird jump
     *   - GAME_OVER    -> reset everything and go back to the start screen
     */
    private void handleKeyPress(int keyCode) {

        // QUESTION 8:
        // If the key is NOT the space bar, leave this method.
        if (keyCode ____ KeyEvent.VK_SPACE) 
            return;
        }

        switch (state) {
            case START_SCREEN:
                state = State.PLAYING;
                break;
            case PLAYING:
                bird.jump();
                break;
            case GAME_OVER:
                resetGame();
                state = State.PLAYING;
                break;
        }
    }

    /**
     * Resets all game objects back to their starting conditions.
     * Called when the player restarts after losing.
     */
    private void resetGame() {
        bird.reset(PANEL_HEIGHT / 2.0);
        pipes.clear();
        frameCount = 0;
        if (score > bestScore) {
            bestScore = score;
        }
        // BONUS QUESTION 3: Resetting the score
        score = ___;
    }

    /**
     * THE GAME LOOP. This method is called automatically ~60 times per
     * second by the Timer created in the constructor. Every call
     * represents one "frame" of the game.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (state == State.PLAYING) {
            update();
        }
        // repaint() schedules paintComponent(...) to run, redrawing
        // everything with the latest positions.
        repaint();
    }

    /**
     * Updates the position of every game object by one frame, and checks
     * for scoring / collisions. Only called while state == PLAYING.
     */
    private void update() {
        bird.update();
        spawnPipesIfNeeded();
        updatePipesAndScore();
        checkCollisions();
    }

    /** Adds a new pipe every FRAMES_BETWEEN_PIPES frames. */
    private void spawnPipesIfNeeded() {
        frameCount++;

        // QUESTION 9:
        // The remainder is zero when it is time to create a pipe.
        // Complete the comparison.
        if (frameCount % FRAMES_BETWEEN_PIPES ____ 0) {

            // Choose a random vertical position for the gap, leaving some
            // margin at the top and above the ground so it's always
            // possible to fly through.
            int minGapY = 60;
            int maxGapY = PANEL_HEIGHT - GROUND_HEIGHT - PIPE_GAP_HEIGHT - 60;
            int gapY = minGapY + random.nextInt(maxGapY - minGapY);

            pipes.add(new Pipe(PANEL_WIDTH, PIPE_WIDTH, gapY, PIPE_GAP_HEIGHT, PANEL_HEIGHT - GROUND_HEIGHT, PIPE_SPEED));
        }
    }

    /** Moves every pipe left, removes off-screen pipes, and awards points. */
    private void updatePipesAndScore() {
        for (Pipe pipe : pipes) {
            pipe.update();

            // Award a point the first time a pipe's right edge passes the bird.
            if (!pipe.isScored() && pipe.getX() + pipe.getWidth() < BIRD_X) {
                pipe.markScored();
                
                // QUESTION 10:
                // The player passed a pipe. Increase the score by one.
                ____________;
            }
        }

        // removeIf is a clean, modern way to delete every element in a
        // list that matches a condition - here, pipes that scrolled off
        // the left edge of the screen.
        pipes.removeIf(Pipe::isOffScreen);
    }

    /**
     * Checks whether the bird has hit a pipe or the ground/ceiling.
     * We rely on java.awt.Rectangle.intersects(), which does simple
     * "bounding box" collision detection - much easier to understand than
     * pixel-perfect collision, and plenty accurate for a simple game.
     */
    private void checkCollisions() {
        // Hit the ground?
        if (bird.getY() + bird.getSize() >= PANEL_HEIGHT - GROUND_HEIGHT) {
            endGame();
            return;
        }
        // Hit the ceiling?
        if (bird.getY() <= 0) {
            endGame();
            return;
        }
        // Hit any pipe?
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopBounds())
                    || bird.getBounds().intersects(pipe.getBottomBounds())) {
                endGame();
                return;
            }
        }
    }
    // BONUS QUESTION 2: Game-over state
    private void endGame() {
      state = _____________;
}

    /**
     * Swing calls this method automatically whenever the panel needs to
     * be redrawn (for example, after we call repaint()). NEVER call this
     * method directly yourself - always call repaint() and let Swing
     * decide when to actually paint.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // clears the panel first
        Graphics2D g2 = (Graphics2D) g;

        // Smooths out curved edges (circles, etc.) so they don't look blocky.
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawBackground(g2);
        for (Pipe pipe : pipes) {
            pipe.draw(g2);
        }
        drawGround(g2);
        bird.draw(g2);
        drawUI(g2);
    }

    private void drawBackground(Graphics2D g) {
        g.setColor(new Color(112, 197, 206)); // sky blue
        g.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
    }

    private void drawGround(Graphics2D g) {
        g.setColor(new Color(222, 184, 135)); // sandy brown
        g.fillRect(0, PANEL_HEIGHT - GROUND_HEIGHT, PANEL_WIDTH, GROUND_HEIGHT);
        g.setColor(new Color(139, 105, 20));
        g.fillRect(0, PANEL_HEIGHT - GROUND_HEIGHT, PANEL_WIDTH, 6);
    }

    /** Draws score text and the start/game-over overlays. */
    private void drawUI(Graphics2D g) {
        g.setFont(new Font("SansSerif", Font.BOLD, 48));
        g.setColor(Color.WHITE);
        drawCenteredString(g, String.valueOf(score), PANEL_WIDTH / 2, 80);

        if (state == State.START_SCREEN) {
            g.setFont(new Font("SansSerif", Font.BOLD, 32));
            drawCenteredString(g, "Flappy Bird", PANEL_WIDTH / 2, PANEL_HEIGHT / 3);
            g.setFont(new Font("SansSerif", Font.PLAIN, 20));
            drawCenteredString(g, "Press SPACE to start", PANEL_WIDTH / 2, PANEL_HEIGHT / 3 + 50);
        } else if (state == State.GAME_OVER) {
            g.setFont(new Font("SansSerif", Font.BOLD, 36));
            drawCenteredString(g, "Game Over", PANEL_WIDTH / 2, PANEL_HEIGHT / 3);
            g.setFont(new Font("SansSerif", Font.PLAIN, 20));
            drawCenteredString(g, "Score: " + score + "   Best: " + bestScore, PANEL_WIDTH / 2, PANEL_HEIGHT / 3 + 40);
            drawCenteredString(g, "Press SPACE to play again", PANEL_WIDTH / 2, PANEL_HEIGHT / 3 + 70);
        }
    }

    /** Small helper so we don't repeat font-centering math everywhere. */
    private void drawCenteredString(Graphics2D g, String text, int centerX, int y) {
        FontMetrics metrics = g.getFontMetrics();
        int x = centerX - metrics.stringWidth(text) / 2;
        g.drawString(text, x, y);
    }
}
