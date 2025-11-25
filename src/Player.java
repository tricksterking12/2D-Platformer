import java.awt.Color;
import java.awt.event.KeyEvent;

public class Player {
    // Position and size
    private double x;
    private double y;
    private double radius;

    // Movement and physics state
    private double xVelocity;
    private double yVelocity;
    public boolean onGround; // Public for easy access by Physics engine

    // Player state
    private boolean alive;
    private Color color;

    public Player(double x, double y) {
        // Constructor for a new player
        this.x = x;
        this.y = y;
        this.radius = 3;
        this.xVelocity = 0;
        this.yVelocity = 0;
        this.alive = true;
        this.color = Color.BLUE;
        this.onGround = false;
    }

    public void inputs(double horizontalAcceleration, double maxHorizontalSpeed, double jumpStrength) {
        boolean left = StdDraw.isKeyPressed(KeyEvent.VK_A);
        boolean right = StdDraw.isKeyPressed(KeyEvent.VK_D);
        boolean jump = StdDraw.isKeyPressed(KeyEvent.VK_W) || StdDraw.isKeyPressed(KeyEvent.VK_SPACE);

        // Horizontal movement based on acceleration
        if (right) {
            xVelocity += horizontalAcceleration;
        } else if (left) {
            xVelocity -= horizontalAcceleration;
        }

        // Capping speed
        if (xVelocity > maxHorizontalSpeed) {
            xVelocity = maxHorizontalSpeed;
        } else if (xVelocity < -maxHorizontalSpeed) {
            xVelocity = -maxHorizontalSpeed;
        }

        // Jumping
        if (jump && onGround) {
            yVelocity = jumpStrength;
            onGround = false; // Prevent double-jumping before next physics update
        }
    }

    public void draw() {
        StdDraw.setPenColor(color);
        // Draw player relative to bottom-center coordinate
        StdDraw.filledSquare(this.x, this.y + this.radius, this.radius);
    }

    // --- Getters and Setters for Physics Engine ---

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getRadius() {
        return radius;
    }

    public double getxVelocity() {
        return xVelocity;
    }

    public void setxVelocity(double xVelocity) {
        this.xVelocity = xVelocity;
    }

    public double getyVelocity() {
        return yVelocity;
    }

    public void setyVelocity(double yVelocity) {
        this.yVelocity = yVelocity;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setPos(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void takeDamage(int damage) {
        //TODO: fix this
    }
}
