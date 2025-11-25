import java.util.List;
import java.awt.geom.Rectangle2D;

public class Physics {

    // Physics Constants
    private static final double GRAVITY = -0.7; // Pixels per frame per frame (downward acceleration)
    private static final double MAX_HORIZONTAL_SPEED = 5.0; // Max horizontal speed
    private static final double HORIZONTAL_ACCELERATION = 0.5; // How quickly speed increases/decreases
    private static final double FRICTION = 0.85; // Multiplier to slow down horizontal movement (0.0 to 1.0)
    private static final double JUMP_STRENGTH = 12.0; // Initial upward velocity on jump
    private static final double VELOCITY_SNAP_TOLERANCE = 0.1; // Snap very small velocities to 0

    public void applyPhysics(Player player, List<Obstacle> obstacles) {

        // 1. Handle Player Inputs and apply forces (Friction, Gravity)
        player.inputs(HORIZONTAL_ACCELERATION, MAX_HORIZONTAL_SPEED, JUMP_STRENGTH);

        boolean isTryingToMoveHorizontally = StdDraw.isKeyPressed(java.awt.event.KeyEvent.VK_A) || StdDraw.isKeyPressed(java.awt.event.KeyEvent.VK_D);
        if (!isTryingToMoveHorizontally) {
            player.setxVelocity(player.getxVelocity() * FRICTION);
            if (Math.abs(player.getxVelocity()) < VELOCITY_SNAP_TOLERANCE) {
                player.setxVelocity(0);
            }
        }
        player.setyVelocity(player.getyVelocity() + GRAVITY);


        // --- 2. X-AXIS COLLISION ---
        // Move player on X axis
        player.setX(player.getX() + player.getxVelocity());

        // Check for collisions on X axis
        for (Obstacle obstacle : obstacles) {
            Rectangle2D playerRect = new Rectangle2D.Double(
                player.getX() - player.getRadius(),
                player.getY(),
                player.getRadius() * 2,
                player.getRadius() * 2
            );
            Rectangle2D obstacleRect = new Rectangle2D.Double(
                obstacle.getX(),
                obstacle.getY(),
                obstacle.getWidth(),
                obstacle.getHeight()
            );

            if (playerRect.intersects(obstacleRect)) {
                // Collision on X axis, resolve it
                if (player.getxVelocity() > 0) { // Moving right, hit left side of obstacle
                    player.setX(obstacle.getX() - player.getRadius());
                } else if (player.getxVelocity() < 0) { // Moving left, hit right side of obstacle
                    player.setX(obstacle.getX() + obstacle.getWidth() + player.getRadius());
                }
                player.setxVelocity(0);
            }
        }


        // --- 3. Y-AXIS COLLISION ---
        // Move player on Y axis
        player.setY(player.getY() + player.getyVelocity());
        player.onGround = false; // Assume player is in the air unless a Y-collision says otherwise

        // Check for collisions on Y axis
        for (Obstacle obstacle : obstacles) {
            Rectangle2D playerRect = new Rectangle2D.Double(
                player.getX() - player.getRadius(),
                player.getY(),
                player.getRadius() * 2,
                player.getRadius() * 2
            );
            Rectangle2D obstacleRect = new Rectangle2D.Double(
                obstacle.getX(),
                obstacle.getY(),
                obstacle.getWidth(),
                obstacle.getHeight()
            );

            if (playerRect.intersects(obstacleRect)) {
                // Collision on Y axis, resolve it
                if (player.getyVelocity() < 0) { // Moving down, landed on top of obstacle
                    player.setY(obstacle.getY() + obstacle.getHeight());
                    player.setyVelocity(0);
                    player.onGround = true;
                } else if (player.getyVelocity() > 0) { // Moving up, hit bottom of obstacle
                    player.setY(obstacle.getY() - (player.getRadius() * 2));
                    player.setyVelocity(0);
                }
            }
        }
    }

    public boolean checkHazardCollision(Player player, Harm hazard) {
        // Player's bounding box (x, y are bottom-center)
        Rectangle2D playerRect = new Rectangle2D.Double(
            player.getX() - player.getRadius(),
            player.getY(), // bottom edge
            player.getRadius() * 2,
            player.getRadius() * 2
        );

        // Hazard's bounding box (x, y are bottom-left)
        Rectangle2D hazardRect = new Rectangle2D.Double(
            hazard.getX(),
            hazard.getY(),
            hazard.getWidth(),
            hazard.getHeight()
        );

        return playerRect.intersects(hazardRect);
    }
}
