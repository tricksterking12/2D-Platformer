import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class World {

    //vars
    private int startX;
    private int startY;
    private String currentLevelName;
    private String description;
    private String levelStatus;

    //Entities
    public Player player;
    private List<Obstacle> obstacles;
    private List<Harm> hazards;

    //Services
    private YamlManager yamlManager;
    private Physics physicsEngine;
    private Hud hud;

    public World() {

        //Initialize lists
        this.obstacles = new ArrayList<>();
        this.hazards = new ArrayList<>();

        //Initialize Player and Hud
        this.player = new Player(0, 0);
        this.hud = new Hud(player);

        this.yamlManager = new YamlManager();
        this.physicsEngine = new Physics();
    }

    public void update() {

        //run physics - this now also calls player.inputs() internally
        physicsEngine.applyPhysics(player, obstacles);

        //Check for hazard collisions
        for (Harm hazard : hazards) {
            if (physicsEngine.checkHazardCollision(player, hazard)) {
                player.takeDamage(hazard.damage());
            }
        }
    }

    public void draw() {

        //Obstacles
        for (Obstacle obs : obstacles) {
            obs.draw();
        }

        for (Harm hazard : hazards) {
            hazard.draw();
        }

        player.draw();
        hud.draw();

    }

    public void loadLevel(String filePath) {

        //Clear World
        obstacles.clear();
        hazards.clear();

        try {

            //Load ram YAML
            LevelData data = yamlManager.load(filePath);

            //Read Metadata

            //get Level Name
            currentLevelName = data.metadata.get("name");
            description = data.metadata.get("description");


            //process solids
            for (ObstacleData obsData : data.obstacles) {
                obstacles.add(new Obstacle(obsData.x, obsData.y, obsData.w, obsData.h, obsData.type));
            }

            //Process Hazards
            for (ObstacleData hazardData : data.hazards) {
               hazards.add(new Harm(hazardData.x, hazardData.y, hazardData.w, hazardData.h, hazardData.type));
            }

            //set player start position
            String startXStr = data.metadata.get("startX");
            String startYStr = data.metadata.get("startY");

            //if not null
            if (startXStr != null && startYStr != null) {
                //convert string to int
                int startX = Integer.parseInt(startXStr);
                int startY = Integer.parseInt(startYStr);

                //set player position
                player.setPos(startX, startY);
            } else {
                //print error if null
                System.err.println("Warning: player position missing from metadata");
            }


            System.out.println("Loaded Level: " + currentLevelName + "\nDescription: " + description);

            //set level Status
            levelStatus = "RUNNING";

        } catch (Exception e) {
            System.err.println("Failed to load level: " + e.getMessage());
            levelStatus = "Failed to load level";
        }

    }

    public void saveLevel(String filePath, String levelName, String author) throws IOException {
        //TODO: Get current data from player, obstacles, and hazards

        //Call the save method on the YamlManager
        yamlManager.save(this, filePath, levelName, author);
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public String getCurrentLevelName() {
        return currentLevelName;
    }

    public String getDescription() {
        return description;
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public List<Harm> getHazards() {
        return hazards;
    }

    public void generateNewLevel() {
    }

    public boolean isLevelLoaded() {
        return levelStatus.equals("RUNNING");
    }

    public boolean isRunning () {
        return player.isAlive();
    }

}
