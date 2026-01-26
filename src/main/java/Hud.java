import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class Hud implements Disposable {

    private int playerHealth;
    private int maxHealth;
    private float currentTime;
    private int frameCount;
    private double actualFps;

    private BitmapFont font;
    private Texture fullHeart;
    private Texture emptyHeart;
    private Viewport uiViewport;

    public Hud() {
        uiViewport = new ScreenViewport();
        
        if (Gdx.files.internal("data/assets/pixelFont.ttf").exists()) {
            FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("data/assets/pixelFont.ttf"));
            FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
            parameter.size = 48;
            parameter.color = Color.WHITE;
            parameter.borderWidth = 2;
            parameter.borderColor = Color.BLACK;
            parameter.magFilter = Texture.TextureFilter.Linear;
            parameter.minFilter = Texture.TextureFilter.Linear;
            font = generator.generateFont(parameter);
            generator.dispose();
            font.getData().setScale(0.5f);
        } else {
            font = new BitmapFont();
            font.getRegion().getTexture().setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
            font.getData().setScale(1.5f);
        }

        fullHeart = new Texture("data/assets/fullRedHeart.png");
        emptyHeart = new Texture("data/assets/emptyWhiteHeart.png");
    }

    public void update(Player player, double actualFps) {
        this.playerHealth = player.getHealth();
        this.maxHealth = Config.PLAYER_MAX_HEALTH;
        this.actualFps = actualFps;
        currentTime += Gdx.graphics.getDeltaTime();
        frameCount++;
    }

    public void draw(SpriteBatch batch, Player player) {
        uiViewport.apply();
        batch.setProjectionMatrix(uiViewport.getCamera().combined);

        // UI Scale based on 200x100 units
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        float uiScale = screenH / 200f; 

        // Draw text
        font.draw(batch, "Time: " + (int)currentTime, screenW - (300 * uiScale), screenH - (20 * uiScale));
        font.draw(batch, String.format("FPS: %.1f", actualFps), screenW - (300 * uiScale), screenH - (60 * uiScale));
        font.draw(batch, "Coins: " + player.getCoins(), (screenW / 2f) - (100 * uiScale), screenH - (20 * uiScale));

        // Draw Hearts
        float heartSize = 30 * uiScale;
        for (int i = 0; i < maxHealth; i++) {
            Texture texture = (i < playerHealth) ? fullHeart : emptyHeart;
            batch.draw(texture, 20 * uiScale + (i * (heartSize + 10 * uiScale)), screenH - (heartSize + 20 * uiScale), heartSize, heartSize);
        }
    }

    public void resize(int w, int h) {
        uiViewport.update(w, h, true);
    }

    public void dispose() {
        if (font != null) font.dispose();
        if (fullHeart != null) fullHeart.dispose();
        if (emptyHeart != null) emptyHeart.dispose();
    }
}
