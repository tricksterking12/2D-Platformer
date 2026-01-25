import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import java.util.List;
import java.awt.geom.Rectangle2D;

public class Physics {

    public void applyPhysics(Player player, List<GameObject> environment) {
        player.inputs(Config.HORIZONTAL_ACCELERATION, Config.MAX_HORIZONTAL_SPEED, Config.JUMP_STRENGTH);

        boolean isMoving = Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.D);
        if (!isMoving) {
            player.setxVelocity(player.getxVelocity() * Config.FRICTION);
            if (Math.abs(player.getxVelocity()) < Config.VELOCITY_SNAP_TOLERANCE) player.setxVelocity(0);
        }
        player.setyVelocity(player.getyVelocity() + Config.GRAVITY);

        // X-Axis
        player.setX(player.getX() + player.getxVelocity());
        player.setWallDirection(0);
        handleCollisions(player, environment, true);

        // Y-Axis
        player.setY(player.getY() + player.getyVelocity());
        player.onGround = false;
        handleCollisions(player, environment, false);
        
        // Wall Slide
        if (player.getWallDirection() != 0 && player.getyVelocity() < Config.WALL_SLIDE_SPEED) {
            player.setyVelocity(Config.WALL_SLIDE_SPEED);
        }
    }

    private void handleCollisions(Player player, List<GameObject> environment, boolean isX) {
        Rectangle2D playerRect = new Rectangle2D.Double(player.getX() - player.getRadius(), player.getY(), player.getRadius() * 2, player.getRadius() * 2);
        for (GameObject obj : environment) {
            if (!obj.collisionBox.startsWith("Solid")) continue;
            Rectangle2D objRect = new Rectangle2D.Double(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight());

            if (playerRect.intersects(objRect)) {
                if (isX) {
                    if (player.getxVelocity() > 0) {
                        player.setX(obj.getX() - player.getRadius());
                        player.setWallDirection(1);
                    } else if (player.getxVelocity() < 0) {
                        player.setX(obj.getX() + obj.getWidth() + player.getRadius());
                        player.setWallDirection(-1);
                    }
                    player.setxVelocity(0);
                } else {
                    if (player.getyVelocity() < 0) {
                        player.setY(obj.getY() + obj.getHeight());
                        player.onGround = true;
                    } else if (player.getyVelocity() > 0) {
                        player.setY(obj.getY() - (player.getRadius() * 2));
                    }
                    player.setyVelocity(0);
                }
            }
        }
    }

    public boolean checkCollision(Player player, GameObject object) {
        Rectangle2D playerRect = new Rectangle2D.Double(player.getX() - player.getRadius(), player.getY(), player.getRadius() * 2, player.getRadius() * 2);
        Rectangle2D objectRect = new Rectangle2D.Double(object.getX(), object.getY(), object.getWidth(), object.getHeight());
        return playerRect.intersects(objectRect);
    }
}
