import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class LevelData {

    public Map<String, String> metadata;
    public List<ObstacleData> environment;

    //Snake Constructor
    public LevelData() {
        this.metadata = new java.util.HashMap<>();
        this.environment = new ArrayList<>();
    }

    //Saving new data Constructor
    public LevelData(String name, String author, List<GameObject> worldEnvironment) {
        this.metadata = new java.util.HashMap<>();
        this.metadata.put("name", name);
        this.metadata.put("author", author);
        this.metadata.put("date_saved", java.time.LocalDateTime.now().toString());

        // Initialize list
        this.environment = new ArrayList<>();

        // Convert GameObjects to ObstacleData
        for (GameObject obj : worldEnvironment) {
            this.environment.add(new ObstacleData(obj));
        }
    }
}