import java.util.List;
import java.awt.geom.Rectangle2D;

public class Physics {

    public void applyPhysics(Player player, List<GameObject> environment) {

        // 1. Handle Player Inputs and apply forces (Friction, Gravity)
        player.inputs(Config.HORIZONTAL_ACCELERATION, Config.MAX_HORIZONTAL_SPEED, Config.JUMP_STRENGTH);

        boolean isTryingToMoveHorizontally = StdDraw.isKeyPressed(java.awt.event.KeyEvent.VK_A) || StdDraw.isKeyPressed(java.awt.event.KeyEvent.VK_D);
        if (!isTryingToMoveHorizontally) {
            player.setxVelocity(player.getxVelocity() * Config.FRICTION);
            if (Math.abs(player.getxVelocity()) < Config.VELOCITY_SNAP_TOLERANCE) {
                player.setxVelocity(0);
            }
        }
        player.setyVelocity(player.getyVelocity() + Config.GRAVITY);


        // --- 2. X-AXIS COLLISION ---
        // Move player on X axis
        player.setX(player.getX() + player.getxVelocity());

        // Check for collisions on X axis
        for (GameObject obj : environment) {
            
            //Only collide with solid objects
            if (!obj.collisionBox.equals("rectangle")) {
                continue;
            }

            Rectangle2D playerRect = new Rectangle2D.Double(
                player.getX() - player.getRadius(),
                player.getY(),
                player.getRadius() * 2,
                player.getRadius() * 2
            );
            Rectangle2D obstacleRect = new Rectangle2D.Double(
                obj.getX(),
                obj.getY(),
                obj.getWidth(),
                obj.getHeight()
            );

            if (playerRect.intersects(obstacleRect)) {
                // Collision on X axis, resolve it
                if (player.getxVelocity() > 0) { // Moving right, hit left side of obstacle
                    player.setX(obj.getX() - player.getRadius());
                } else if (player.getxVelocity() < 0) { // Moving left, hit right side of obstacle
                    player.setX(obj.getX() + obj.getWidth() + player.getRadius());
                }
                player.setxVelocity(0);
            }
        }


        // --- 3. Y-AXIS COLLISION ---
        // Move player on Y axis
        player.setY(player.getY() + player.getyVelocity());
        player.onGround = false; // Assume player is in the air unless a Y-collision says otherwise

        // Check for collisions on Y axis
        for (GameObject obj : environment) {
            
            //Only collide with solid objects
            if (!obj.collisionBox.equals("rectangle")) {
                continue;
            }

            Rectangle2D playerRect = new Rectangle2D.Double(
                player.getX() - player.getRadius(),
                player.getY(),
                player.getRadius() * 2,
                player.getRadius() * 2
            );
            Rectangle2D obstacleRect = new Rectangle2D.Double(
                obj.getX(),
                obj.getY(),
                obj.getWidth(),
                obj.getHeight()
            );

            if (playerRect.intersects(obstacleRect)) {
                // Collision on Y axis, resolve it
                if (player.getyVelocity() < 0) { // Moving down, landed on top of obstacle
                    player.setY(obj.getY() + obj.getHeight());
                    player.setyVelocity(0);
                    player.onGround = true;
                } else if (player.getyVelocity() > 0) { // Moving up, hit bottom of obstacle
                    player.setY(obj.getY() - (player.getRadius() * 2));
                    player.setyVelocity(0);
                }
            }
        }
    }

    public boolean checkHazardCollision(Player player, GameObject hazard) {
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