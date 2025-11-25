import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class LevelData {

    public Map<String, String> metadata;
    public List<ObstacleData> obstacles;
    public List<ObstacleData> hazards;

    //Snake Constructor
    public LevelData() {
        this.metadata = new java.util.HashMap<>();
        this.obstacles = new ArrayList<>();
        this.hazards = new ArrayList<>();
    }

    //Saving new data Constructor
    public LevelData(String name, String author, List<Obstacle> gameObstacles, List<Harm> gameHazards) {
        this.metadata = new java.util.HashMap<>();
        this.metadata.put("name", name);
        this.metadata.put("author", author);
        this.metadata.put("date_saved", java.time.LocalDateTime.now().toString());

        //Obstacles and Harms
        this.obstacles = new ArrayList<>();

        //Obstacles to Data
        for (Obstacle obs : gameObstacles) {
            this.obstacles.add(new ObstacleData(obs));
        }
        for (Harm harm : gameHazards) {
            this.obstacles.add(new ObstacleData(harm));
        }
    }



}