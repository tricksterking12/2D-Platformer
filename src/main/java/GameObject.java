import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Color;

public class GameObject {

    protected double x, y, width, height;
    protected String type, collisionBox;
    protected int damage = 0;
    protected String interaction = null;
    protected String texturePath = null;
    private Texture texture;

    public GameObject(double x, double y, double width, double height, String type) {
        this.x = x; this.y = y; this.width = width; this.height = height; this.type = type;
        switch (type) {
            case "PLATFORM": this.collisionBox = "SolidRectangle"; this.texturePath = "data/assets/platform.png"; break;
            case "SPIKE": this.collisionBox = "Triangle"; this.texturePath = "data/assets/spike.png"; this.damage = 1; this.interaction = "damage"; break;
            case "GOAL": this.collisionBox = "Rectangle"; this.texturePath = "data/assets/goal.png"; this.interaction = "goal"; break;
            case "COIN": this.collisionBox = "Rectangle"; this.texturePath = "data/assets/coin.png"; this.interaction = "coin"; break;
            default: this.collisionBox = "SolidRectangle"; break;
        }
    }

    public void loadAssets() {
        if (texturePath != null && !Config.LOW_GRAPHICS) {
            try {
                texture = new Texture(texturePath);
                if (type.equals("PLATFORM")) {
                    texture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
                }
            } catch (Exception e) { System.err.println("Could not load texture: " + texturePath); }
        }
    }

    public void drawShapes(ShapeRenderer shapeRenderer) {
        shapeRenderer.set(ShapeRenderer.ShapeType.Filled);
        switch (type) {
            case "PLATFORM": 
                shapeRenderer.setColor(Color.DARK_GRAY); 
                shapeRenderer.rect((float)x, (float)y, (float)width, (float)height); 
                break;
            case "SPIKE": 
                shapeRenderer.setColor(Color.RED); 
                float hw = (float)width / 2f;
                shapeRenderer.triangle((float)x, (float)y, (float)x + hw, (float)y + (float)height, (float)x + (float)width, (float)y);
                break;
            case "GOAL": 
                shapeRenderer.setColor(Color.GREEN); 
                shapeRenderer.rect((float)x, (float)y, (float)width, (float)height); 
                break;
            case "COIN": 
                shapeRenderer.setColor(Color.YELLOW); 
                shapeRenderer.circle((float)x + (float)width/2, (float)y + (float)height/2, (float)width/2); 
                break;
        }
    }

    public void drawTextures(SpriteBatch batch) {
        if (texture == null) return;
        if (type.equals("PLATFORM")) {
            // Tiling: Repeat every 20 world units
            float u2 = (float)width / 20f;
            float v2 = (float)height / 20f;
            // Draw with UV coordinates for perfect tiling, no flip
            batch.draw(texture, (float)x, (float)y, (float)width, (float)height, 0, 0, u2, v2);
        } else {
            batch.draw(texture, (float)x, (float)y, (float)width, (float)height);
        }
    }

    public Texture getTexture() { return texture; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getHeight() { return height; }
    public double getWidth() { return width; }
    public String getType() { return type; }
    public int getDamage() { return damage; }
    public void setDamage(int damage) { this.damage = damage; }
    public boolean hasInteraction() { return interaction != null; }
    public String getInteraction() { return interaction; }
    public void dispose() { if (texture != null) texture.dispose(); }
}