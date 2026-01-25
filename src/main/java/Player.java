import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player {
    private double x, y;
    private double radius;
    private double xVelocity, yVelocity;
    public boolean onGround;
    private int wallDirection = 0;

    private int health;
    private int maxHealth = Config.PLAYER_MAX_HEALTH;
    private int coins = 0;
    private int immunityCountDown;

    private Texture happyTexture;
    private Texture sadTexture;

    public Player(double x, double y) {
        this.x = x;
        this.y = y;
        this.radius = Config.PLAYER_RADIUS;
        this.health = maxHealth;
    }

    public void loadAssets() {
        happyTexture = new Texture("data/assets/happyPlayer.png");
        sadTexture = new Texture("data/assets/sadPlayer.png");
    }

    public void inputs(double horizontalAcceleration, double maxHorizontalSpeed, double jumpStrength) {
        boolean left = Gdx.input.isKeyPressed(Input.Keys.A);
        boolean right = Gdx.input.isKeyPressed(Input.Keys.D);
        boolean jump = Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.SPACE);

        if (right) xVelocity += horizontalAcceleration;
        else if (left) xVelocity -= horizontalAcceleration;

        if (xVelocity > maxHorizontalSpeed) xVelocity = maxHorizontalSpeed;
        else if (xVelocity < -maxHorizontalSpeed) xVelocity = -maxHorizontalSpeed;

        if (jump) {
            if (onGround) {
                yVelocity = jumpStrength;
                onGround = false;
            } else if (wallDirection != 0) {
                yVelocity = Config.WALL_JUMP_FORCE_Y;
                xVelocity = -wallDirection * Config.WALL_JUMP_FORCE_X;
            }
        }
    }

    public void draw(SpriteBatch batch) {
        Texture currentTexture = (health <= 2) ? sadTexture : happyTexture;
        batch.draw(currentTexture, (float)(x - radius), (float)y, (float)(radius * 2), (float)(radius * 2));
    }

    // Standard getters/setters maintained for Physics engine
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getRadius() { return radius; }
    public double getxVelocity() { return xVelocity; }
    public void setxVelocity(double xVelocity) { this.xVelocity = xVelocity; }
    public double getyVelocity() { return yVelocity; }
    public void setyVelocity(double yVelocity) { this.yVelocity = yVelocity; }
    public int getHealth() { return health; }
    public boolean isAlive() { return health >= 1; }
    public void takeDamage(int damage) { /* Existing damage logic */ }
    public void die() { this.health = 0; }
    public void addCoin() { this.coins++; }
    public int getCoins() { return coins; }
    public int getImmunityCountDown() { return immunityCountDown; }
    public void lowerImmunityCount() { if (immunityCountDown > 0) immunityCountDown--; }
    public void setWallDirection(int direction) { this.wallDirection = direction; }
    public int getWallDirection() { return wallDirection; }
    public void setPos(int x, int y) { this.x = x; this.y = y; }

    public void dispose() {
        if (happyTexture != null) happyTexture.dispose();
        if (sadTexture != null) sadTexture.dispose();
    }
}