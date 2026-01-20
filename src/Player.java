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
    private int health;
    private Color color;
    private int lastDamageFrame = 0;
    private int immunityFrames = Config.PLAYER_IMMUNITY_FRAMES;
    private int immunityCountDown;
    private boolean tookDamage = false;
    private int maxHealth = Config.PLAYER_MAX_HEALTH;

    public Player(double x, double y) {
        // Constructor for a new player
        this.x = x;
        this.y = y;
        this.radius = Config.PLAYER_RADIUS;
        this.xVelocity = 0;
        this.yVelocity = 0;
        this.health = maxHealth;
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

        if(health <= 2) {
            StdDraw.picture(x, y + 2.75, "data/assets/sadPlayer.png", 10, 10, 0);
        } else {
            StdDraw.picture(x, y + 2.75, "data/assets/happyPlayer.png", 10, 10, 0);
        }
    }

    public int getHealth() {
        return health;
    }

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
        return health >= 1;
    }

    public void setPos(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void takeDamage(int damage) {

        int frameCount = World.hud.getFrameCount();

        if (lastDamageFrame + immunityFrames < frameCount) {
            health = health - damage;
            lastDamageFrame = frameCount;
            tookDamage = true;
        } else {
            tookDamage = false;
        }

        if (tookDamage) {
            immunityCountDown = immunityFrames;
        }

    }

    public boolean getTookDamage() {
        return tookDamage;
    }

    public int getImmunityCountDown() {
        return immunityCountDown;
    }

    public void lowerImmunityCount() {

        if (immunityCountDown > 0) {
            immunityCountDown--;
        }
    }

    public int getMaxHealth() {
        return maxHealth;
    }
}

