import java.util.Objects;

public class ObstacleData {

    public String type;
    public int x;
    public int y;
    public int w;
    public int h;
    public int damage;

    // SnakeYAML constructor
    public ObstacleData() {
    }

    // Constructor for saving any GameObject
    public ObstacleData(GameObject gameObject) {
        Objects.requireNonNull(gameObject, "GameObject cannot be null");
        this.type = gameObject.getType();
        this.x = (int) gameObject.getX();
        this.y = (int) gameObject.getY();
        this.w = (int) gameObject.getWidth();
        this.h = (int) gameObject.getHeight();
        this.damage = gameObject.getDamage();
    }
}