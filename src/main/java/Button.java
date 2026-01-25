import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class Button {

    private final Rectangle bounds;
    private final String text;
    private final type btnType;
    private boolean isActive = false;
    private final GlyphLayout layout = new GlyphLayout();

    public enum type {
        Push, Toggle, Switch
    }

    public Button(String text, type type, float x, float y, float width, float height) {
        this.text = text;
        this.btnType = type;
        this.bounds = new Rectangle(x, y, width, height);
    }

    public void drawShapes(ShapeRenderer shapeRenderer) {
        shapeRenderer.rect(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public void drawText(SpriteBatch batch, BitmapFont font, float x, float y, float w, float h) {
        font.setColor(Color.BLACK);
        layout.setText(font, text);
        float tx = x + (w - layout.width) / 2;
        float ty = y + (h + layout.height) / 2;
        font.draw(batch, text, tx, ty);
    }

    public boolean contains(float x, float y) {
        return this.bounds.contains(x, y);
    }

    public String getText() { return text; }
    public type getType() { return btnType; }
    public float getX() { return bounds.x; }
    public float getY() { return bounds.y; }
    public float getWidth() { return bounds.width; }
    public float getHeight() { return bounds.height; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
}
