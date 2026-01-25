import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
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
        uiViewport = new FitViewport(800, 450);
        
        // Check if the font file exists before creating the generator to prevent crash
        if (Gdx.files.internal("data/assets/pixelFont.ttf").exists()) {
            FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("data/assets/pixelFont.ttf"));
            FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
            parameter.size = 48; // Higher resolution for generation
            parameter.color = Color.WHITE;
            parameter.borderWidth = 2;
            parameter.borderColor = Color.BLACK;
            // Use Linear filtering for the generated font to ensure it's crisp
            parameter.magFilter = Texture.TextureFilter.Linear;
            parameter.minFilter = Texture.TextureFilter.Linear;
            font = generator.generateFont(parameter);
            font.getData().setScale(0.5f); // Scale back down for layout consistency
            generator.dispose();
        } else {
            // Fallback to default font with better filtering
            font = new BitmapFont();
            font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            font.getData().setScale(1.5f);
            System.err.println("Warning: data/assets/pixelFont.ttf not found. Falling back to default font.");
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

        font.draw(batch, "Time: " + (int)currentTime, 650, 430);
        font.draw(batch, String.format("FPS: %.1f", actualFps), 650, 390);
        font.draw(batch, "Coins: " + player.getCoins(), 350, 430);

        float heartSize = 30;
        for (int i = 0; i < maxHealth; i++) {
            Texture texture = (i < playerHealth) ? fullHeart : emptyHeart;
            // Align hearts to top-left correctly
            batch.draw(texture, 20 + (i * (heartSize + 5)), 400, heartSize, heartSize);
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
