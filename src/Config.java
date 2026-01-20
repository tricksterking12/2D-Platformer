
public final class Config {

    // This is a utility class and should not be instantiated.
    private Config() {}

    // =========================================================================
    // Game Settings
    // =========================================================================
    /**
     * The target frames per second for the game loop.
     */
    public static final int FPS = 20;


    // =========================================================================
    // Physics Constants
    // =========================================================================
    /**
     * Downward acceleration applied to the player each frame.
     */
    public static final double GRAVITY = -0.7;
    /**
     * The maximum horizontal speed the player can reach.
     */
    public static final double MAX_HORIZONTAL_SPEED = 5.0;
    /**
     * The value added to the player's horizontal velocity each frame when moving.
     */
    public static final double HORIZONTAL_ACCELERATION = 0.5;
    /**
     * A multiplier applied to horizontal velocity when no movement keys are pressed. (0.0 to 1.0)
     */
    public static final double FRICTION = 0.85;
    /**
     * The initial upward velocity applied to the player when they jump.
     */
    public static final double JUMP_STRENGTH = 12.0;
    /**
     * If the absolute value of the player's velocity is below this, it will be snapped to 0.
     */
    public static final double VELOCITY_SNAP_TOLERANCE = 0.1;


    // =========================================================================
    // Player Constants
    // =========================================================================
    /**
     * The radius of the player's collision and drawing shape.
     */
    public static final double PLAYER_RADIUS = 3.0;
    /**
     * The player's maximum health.
     */
    public static final int PLAYER_MAX_HEALTH = 5;
    /**
     * The number of frames the player is immune after taking damage. (1.0 * FPS = 1 second)
     */
    public static final int PLAYER_IMMUNITY_FRAMES = (int) (1.0 * FPS);

}
