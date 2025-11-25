import java.util.Objects;


public class ObstacleData {

    public String type;
    public int x;
    public int y;
    public int w;
    public int h;
    public int damage;

    //Snake Constructor
    public ObstacleData() {
    }

    //Constructor for new obstacles and Saving
    public ObstacleData(Obstacle obstacle) {
        Objects.requireNonNull(obstacle, "Obstacle can not be null");
        this.type = obstacle.getType();
        this.x = (int) obstacle.getX();
        this.y = (int) obstacle.getY();
        this.w = (int) obstacle.getWidth();
        this.h = (int) obstacle.getHeight();
    }

    //Constructor for new obstacles and Saving
    public ObstacleData(Harm harm) {
        Objects.requireNonNull(harm, "Obstacle can not be null");
        this.type = harm.getType();
        this.damage = harm.damage();
        this.x = (int) harm.getX();
        this.y = (int) harm.getY();
        this.w = (int) harm.getWidth();
        this.h = (int) harm.getHeight();
    }

}
