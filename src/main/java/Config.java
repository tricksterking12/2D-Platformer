
public final class Config {

    // This is a utility class and should not be instantiated.
    private Config() {}

    // =========================================================================
    // Game Settings
    // =========================================================================
    /**
     * The target frames per second for the game loop.
     */
    public static final int FPS = 60;


    // =========================================================================
    // Physics Constants
    // =========================================================================
    /**
     * Downward acceleration applied to the player each frame.
     */
    public static final double GRAVITY = -0.0375;
    /**
     * The maximum horizontal speed the player can reach.
     */
    public static final double MAX_HORIZONTAL_SPEED = 0.625;
    /**
     * The value added to the player's horizontal velocity each frame when moving.
     */
    public static final double HORIZONTAL_ACCELERATION = 0.05;
    /**
     * A multiplier applied to horizontal velocity when no movement keys are pressed. (0.0 to 1.0)
     */
    public static final double FRICTION = 0.95;
    /**
     * The initial upward velocity applied to the player when they jump.
     */
    public static final double JUMP_STRENGTH = 1.25;
    /**
     * If the absolute value of the player's velocity is below this, it will be snapped to 0.
     */
    public static final double VELOCITY_SNAP_TOLERANCE = 0.01;
    /**
     * The horizontal force applied when wall jumping.
     */
    public static final double WALL_JUMP_FORCE_X = 0.5;
    /**
     * The vertical force applied when wall jumping.
     */
    public static final double WALL_JUMP_FORCE_Y = 1.25;
    /**
     * Max downward speed when sliding down a wall.
     */
    public static final double WALL_SLIDE_SPEED = -0.25;


    // =========================================================================
    // Player Constants
    // =========================================================================
    /**
     * The radius of the player's collision and drawing shape.
     */
    public static final double PLAYER_RADIUS = 4.0;
    /**
     * The player's maximum health.
     */
    public static final int PLAYER_MAX_HEALTH = 5;
    /**
     * The number of frames the player is immune after taking damage. (1.0 * FPS = 1 second)
     */
    public static final int PLAYER_IMMUNITY_FRAMES = (int) (0.75 * FPS);

    // =========================================================================
    // Window Settings
    // =========================================================================
    public static final int DEFAULT_WINDOW_WIDTH = 800;
    public static final int DEFAULT_WINDOW_HEIGHT = 450;

    // =========================================================================
    // Camera Settings
    // =========================================================================
    /**
     * Vertical offset for the camera. 
     * 0.0 centers the player. 
     * 0.2 puts the player at 40% height (shows more sky).
     * -0.1 would put the player higher up (shows more ground).
     */
    public static final double CAMERA_VERTICAL_OFFSET = 0.0;
    /**
     * How quickly the camera follows the player (0.0 to 1.0).
     * 1.0 is instant, 0.1 is smooth/delayed.
     */
    public static final double CAMERA_SMOOTHING = 0.5;

    // =========================================================================
    // User Settings
    // =========================================================================
    public static boolean FULLSCREEN = false;
    public static boolean LOW_GRAPHICS = false;
    public static float VOLUME = 1.0f; // 0.0 to 1.0

}
