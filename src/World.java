import java.awt.*;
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
    //Merged environment list (Obstacles + Hazards)
    private List<GameObject> environment;

    //Services
    private YamlManager yamlManager;
    private Physics physicsEngine;
    public static Hud hud;

    public World(int fps) {

        //Initialize lists
        this.environment = new ArrayList<>();

        //Initialize Player and Hud
        player = new Player(0, 0);
        hud = new Hud(player, fps);

        //Initialize Services
        yamlManager = new YamlManager();
        physicsEngine = new Physics();

    }

    public void update() {

        //run physics - this handles solid collision
        physicsEngine.applyPhysics(player, environment);

        //Check for hazard collisions (damage)
        for (GameObject obj : environment) {
            if (obj.getDamage() > 0) {
                if (physicsEngine.checkHazardCollision(player, obj)) {
                    player.takeDamage(obj.getDamage());
                }
            }
        }

        hud.update(player);

    }

    public void draw() {

        Color damageColor = new Color(255, 80, 80);

        if (player.getImmunityCountDown() > 0) {
            StdDraw.setPenColor(damageColor);
            StdDraw.filledRectangle(0, 0, Start.xScale, Start.yScale);
        }

        player.lowerImmunityCount();

        //Draw Environment
        for (GameObject obj : environment) {
            obj.draw();
        }

        player.draw();
        hud.draw();

    }

    public void loadLevel(String filePath) {

        //Clear World
        environment.clear();

        try {

            //Load ram YAML
            LevelData data = yamlManager.load(filePath);

            //Read Metadata

            //get Level Name
            currentLevelName = data.metadata.get("name");
            description = data.metadata.get("description");


            //process environment
            if (data.environment != null) {
                for (ObstacleData obsData : data.environment) {
                    GameObject obj = new GameObject(obsData.x, obsData.y, obsData.w, obsData.h, obsData.type);
                    obj.setDamage(obsData.damage);
                    environment.add(obj);
                }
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

    public List<GameObject> getEnvironment() {
        return environment;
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
