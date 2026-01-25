import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class Slider {
    private final Rectangle bounds;
    private float value; // 0.0 to 1.0
    private final Color trackColor = Color.GRAY;
    private final Color handleColor = Color.DARK_GRAY;
    private boolean isDragging = false;

    public Slider(float x, float y, float width, float height, float initialValue) {
        this.bounds = new Rectangle(x, y, width, height);
        this.value = initialValue;
    }

    public void update(float mx, float my, boolean isMousePressed) {
        if (isMousePressed) {
            Rectangle grabArea = new Rectangle(bounds.x, bounds.y - 10, bounds.width, bounds.height + 20);
            if (isDragging || grabArea.contains(mx, my)) {
                isDragging = true;
                float relativeX = mx - bounds.x;
                value = Math.max(0, Math.min(1, relativeX / bounds.width));
            }
        } else {
            isDragging = false;
        }
    }

    public void drawShapes(ShapeRenderer shapeRenderer) {
        shapeRenderer.set(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(trackColor);
        shapeRenderer.rect(bounds.x, bounds.y + bounds.height / 4, bounds.width, bounds.height / 2);

        float handleX = bounds.x + (value * bounds.width);
        shapeRenderer.setColor(handleColor);
        shapeRenderer.circle(handleX, bounds.y + bounds.height / 2, bounds.height);
    }

    public void drawText(SpriteBatch batch, BitmapFont font) {
        font.setColor(Color.BLACK);
        font.draw(batch, String.format("%.0f%%", value * 100), bounds.x + bounds.width + 10, bounds.y + bounds.height);
    }

    public float getValue() { return value; }
    public float getX() { return bounds.x; }
    public float getY() { return bounds.y; }
    public float getWidth() { return bounds.width; }
    public float getHeight() { return bounds.height; }
}
