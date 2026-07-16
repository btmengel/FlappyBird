# Flappy Bird Java Code Challenge

## Your Mission

Welcome, game developers!

This Flappy Bird project is almost complete, but a few small pieces of code are missing. Your job is to read the comments, think like a programmer, and recover the missing code.

When all the missing pieces are correct, the game should run normally. You will be able to press the space bar to fly through pipes and earn points.

## Learning Goals

By completing this challenge, you will practice:

- Reading and understanding Java code
- Working with numbers, text, and Boolean values
- Updating an object's position and speed
- Using comparison operators
- Understanding coordinates and movement
- Testing and fixing a program

## Project Files

The project has four important Java files:

- `Main.java` creates and displays the game window.
- `Bird.java` controls the bird's movement and appearance.
- `Pipe.java` controls the pipes and moves them across the screen.
- `GamePanel.java` runs the game, checks collisions, and keeps score.

You do not need to understand every line yet. Focus on the numbered questions and use the nearby comments as clues.

## Before You Begin

1. Open the project in your Java editor.
2. Find each numbered `QUESTION` in the Java files.
3. Replace the blank with valid Java code.
4. Do not delete parentheses, braces, or semicolons unless a question tells you to.
5. Run the project regularly instead of waiting until the end.

In the questions below, a line such as `________` represents missing code. Type your answer in place of the blank. Do not leave the underscore characters in your program.

---

## Level 1: Getting the Game Started

### Question 1: Give the window a title

File: `Main.java`

Create the window with this title:

`Flappy Bird - Simplified Edition`

```java
JFrame window = new JFrame(____________________________);
```

Hint: Text in Java must be placed inside double quotation marks.

### Question 2: Make the window visible

File: `Main.java`

```java
window.setVisible(________);
```

Hint: Java has two Boolean values: `true` and `false`. Which one means “yes, show it”?

### Question 3: Set the bird's starting speed

File: `Bird.java`

The bird should begin without moving up or down.

```java
this.velocity = ________;
```

Hint: What number means no movement?

### Level 1 Checkpoint

Run the project. You should see a window with the game inside it. If the program does not run, read the first error message and check the line number it mentions.

---

## Level 2: Making Things Move

### Question 4: Apply gravity

File: `Bird.java`

Gravity should be added to the bird's vertical speed during every frame.

```java
velocity ______ gravity;
```

Hint: Java has a short operator that means “add this value to the current value.”

### Question 5: Move the bird

File: `Bird.java`

Update the bird's vertical position using its current speed.

```java
y += __________;
```

Hint: Which variable stores the bird's current vertical speed?

### Question 6: Make the bird jump upward

File: `Bird.java`

In this game, positive vertical values move the bird downward. A jump must move the bird in the opposite direction.

```java
velocity = ______________;
```

Hint: Should `jumpStrength` be positive or negative?

### Question 7: Move pipes to the left

File: `Pipe.java`

```java
x ______ speed;
```

Hint: Moving left means the pipe's horizontal position must get smaller.

### Level 2 Checkpoint

Run the game and press the space bar.

Check these behaviors:

- The bird falls when you do nothing.
- The bird moves upward when you press the space bar.
- Gravity pulls the bird down again.
- The pipes move from right to left.

If something moves in the wrong direction, inspect the `+` and `-` signs in your answers.

---

## Level 3: Adding the Game Rules

### Question 8: Check for the space bar

File: `GamePanel.java`

If the pressed key is **not** the space bar, the method should stop.

```java
if (keyCode ____ KeyEvent.VK_SPACE) {
    return;
}
```

Hint: Which comparison operator means “not equal to”?

### Question 9: Decide when to create a pipe

File: `GamePanel.java`

The `%` operator finds a remainder. When the remainder is zero, it is time to create another pipe.

```java
if (frameCount % FRAMES_BETWEEN_PIPES ____ 0) {
```

Hint: Use the Java comparison operator that means “is equal to.” It uses two symbols, not one.

### Question 10: Increase the score

File: `GamePanel.java`

The player has passed a pipe. Increase `score` by exactly one.

```java
____________;
```

Hint: Java has a two-symbol shortcut for increasing a variable by one.

### Level 3 Checkpoint

Run and play the game. Confirm that:

- The space bar starts the game.
- The space bar makes the bird jump.
- New pipes appear.
- Passing a pipe increases the score.
- Touching a pipe, the ceiling, or the ground ends the game.
- Pressing the space bar after losing starts a new game.

---

## Bonus Challenges

Complete these only after the main game works.

### Bonus 1: Find an off-screen pipe

File: `Pipe.java`

A pipe is completely off-screen when its right edge is to the left of position zero.

```java
public boolean isOffScreen() {
    return __________________;
}
```

Hint: The right edge of the pipe is its horizontal position plus its width.

### Bonus 2: End the game

File: `GamePanel.java`

```java
private void endGame() {
    state = __________________;
}
```

Hint: Look at the three choices inside the `State` enum near the top of the file.

### Bonus 3: Reset the score

File: `GamePanel.java`

```java
score = ______;
```

Hint: A new game should begin with no points.

---

## Test Like a Programmer

Programmers rarely get every answer correct on the first attempt. Testing and fixing are normal parts of programming.

If the program does not compile:

1. Read the first error message.
2. Find the file and line number in the message.
3. Check spelling and capital letters.
4. Check quotation marks and semicolons.
5. Check that every `(` has a `)` and every `{` has a `}`.
6. Make one change, then run the program again.

If the program runs but behaves strangely:

- A bird jumping downward probably has the wrong sign.
- Pipes moving right probably use addition instead of subtraction.
- No pipes appearing may mean the comparison in Question 9 is incorrect.
- A score that does not change may mean Question 10 is incomplete.

## Game Designer Experiments

After finishing the missing code, change one value at a time and observe the result.

Try changing:

- `GRAVITY` to change how quickly the bird falls.
- `JUMP_STRENGTH` to change the power of a jump.
- `PIPE_GAP_HEIGHT` to make the game easier or harder.
- `PIPE_SPEED` to change how quickly the pipes move.
- `FRAMES_BETWEEN_PIPES` to change how often pipes appear.
- The RGB color numbers in `Bird.java` or `Pipe.java`.
- The game's window title in `Main.java`.

Before each experiment, write a prediction:

> I predict that changing __________ from __________ to __________ will cause __________.

After testing, write what happened:

> I observed that ________________________________________________.

## Final Reflection

Answer these questions after your game works:

1. Which class controls the bird?
2. Which variable stores the bird's up-and-down speed?
3. Why does jumping use a negative value?
4. How do the pipes appear to move toward the bird?
5. What happens during one frame of the game?
6. Which challenge was the most difficult, and how did you solve it?

## Finished?

Congratulations—you recovered the missing Java code and tested a working game!

Show your completed game to your teacher. Be ready to explain at least one line you recovered and one game-design value you experimented with.
