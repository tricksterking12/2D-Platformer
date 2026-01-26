import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class World {
    private String currentLevelName;
    private boolean goal = false;
    private boolean hasBounds = false;
    private double boundsX, boundsY, boundsW, boundsH;

    public Player player;
    private List<GameObject> environment;
    private Physics physicsEngine;
    private OrthographicCamera camera;
    private Viewport viewport;

    public World(Viewport viewport) {
        this.environment = new ArrayList<>();
        this.player = new Player(0, 0);
        this.physicsEngine = new Physics();
        this.viewport = viewport;
        this.camera = (OrthographicCamera) viewport.getCamera();
    }

    public void update() {
        physicsEngine.applyPhysics(player, environment);
        if (hasBounds && (player.getX() < boundsX || player.getX() > boundsX + boundsW || player.getY() < boundsY)) player.die();

        Iterator<GameObject> it = environment.iterator();
        while (it.hasNext()) {
            GameObject obj = it.next();
            if (obj.getDamage() > 0 || obj.hasInteraction()) {
                if (physicsEngine.checkCollision(player, obj)) {
                    if (obj.getDamage() > 0) player.takeDamage(obj.getDamage());
                    if (obj.getInteraction() != null) {
                        if (obj.getInteraction().equals("goal")) goal = true;
                        if (obj.getInteraction().equals("coin")) { player.addCoin(); it.remove(); }
                    }
                }
            }
        }
        float targetX = (float)player.getX();
        float targetY = (float)player.getY() + 10;
        camera.position.x += (targetX - camera.position.x) * 0.1f;
        camera.position.y += (targetY - camera.position.y) * 0.1f;
        camera.update();
    }

    public void draw(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);
        
        // 1. Draw Shapes
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (GameObject obj : environment) if (Config.LOW_GRAPHICS || obj.getTexture() == null) obj.drawShapes(shapeRenderer);
        shapeRenderer.end();

        // 2. Draw Textures
        batch.begin();
        for (GameObject obj : environment) if (!Config.LOW_GRAPHICS && obj.getTexture() != null) obj.drawTextures(batch);
        player.draw(batch);
        batch.end();
    }

    public void loadLevel(String path) {
        environment.clear();
        this.goal = false;
        YamlManager yamlManager = new YamlManager();
        try {
            LevelData data = yamlManager.load("worldsave/" + path); 
            currentLevelName = data.metadata.get("name");
            String sX = data.metadata.get("startX"), sY = data.metadata.get("startY");
            if (sX != null && sY != null) player.setPos(Integer.parseInt(sX), Integer.parseInt(sY));
            
            String bX = data.metadata.get("boundsX"), bY = data.metadata.get("boundsY"), bW = data.metadata.get("boundsW"), bH = data.metadata.get("boundsH");
            if (bX != null) { boundsX = Double.parseDouble(bX); boundsY = Double.parseDouble(bY); boundsW = Double.parseDouble(bW); boundsH = Double.parseDouble(bH); hasBounds = true; }

            if (data.environment != null) {
                for (ObstacleData obsData : data.environment) {
                    GameObject obj = new GameObject(obsData.x, obsData.y, obsData.w, obsData.h, obsData.type);
                    obj.setDamage(obsData.damage);
                    obj.loadAssets();
                    environment.add(obj);
                }
            }
            player.loadAssets();
        } catch (Exception e) { System.err.println("Failed to load level: " + e.getMessage()); }
    }
    
    public boolean checkGoal() { return goal; }
    public boolean checkIsAlive() { return player.isAlive(); }
    public List<GameObject> getEnvironment() { return environment; }
    public void dispose() {
        for (GameObject obj : environment) obj.dispose();
        player.dispose();
    }
}