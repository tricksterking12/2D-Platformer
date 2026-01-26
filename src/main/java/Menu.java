import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import java.util.ArrayList;
import java.util.List;

public class Menu {

    private final List<Button> mainScreenBtn;
    private final List<Button> settingsScreenBtn;
    private final List<Button> worldSelectionBtn;
    private final List<Button> deathScreenBtn;
    private final Slider volumeSlider;

    private String resultPath = null;
    private String lastLoadedPath = null;
    private boolean mousePressLastFrame = false;
    private Audio audioController;
    
    private Viewport uiViewport;
    private BitmapFont font;

    public enum MenuState {
        MAIN, GETTING_CUSTOM_PATH, WORLD_SELECTION, SETTINGS, GENERATING_WORLD, DEATH_SCREEN, WIN_SCREEN
    }

    private MenuState currentMenuState = MenuState.MAIN;

    public Menu() {
        uiViewport = new ScreenViewport();
        
        font = new BitmapFont();
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        mainScreenBtn = new ArrayList<>();
        settingsScreenBtn = new ArrayList<>();
        deathScreenBtn = new ArrayList<>();

        // Logic coordinates based on 200x100
        float btnW = 80, btnH = 15;
        mainScreenBtn.add(new Button("Load World", Button.type.Push, -40, 15, btnW, btnH));
        mainScreenBtn.add(new Button("New World", Button.type.Push, -40, -5, btnW, btnH));
        mainScreenBtn.add(new Button("Settings", Button.type.Push, -40, -25, btnW, btnH));
        mainScreenBtn.add(new Button("Exit", Button.type.Push, -40, -45, btnW, btnH));

        Button settingsFullScreen = new Button("Fullscreen", Button.type.Toggle, -40, 20, 35, 15);
        settingsFullScreen.setActive(Config.FULLSCREEN);
        Button settingsLowGraphics = new Button("Low Graphics", Button.type.Toggle, 5, 20, 35, 15);
        settingsLowGraphics.setActive(Config.LOW_GRAPHICS);
        settingsScreenBtn.add(settingsFullScreen);
        settingsScreenBtn.add(settingsLowGraphics);
        settingsScreenBtn.add(new Button("Back", Button.type.Push, -40, -40, 80, 15));
        
        volumeSlider = new Slider(5, 0, 35, 5, Config.VOLUME);
        
        deathScreenBtn.add(new Button("Restart", Button.type.Push, -40, 0, 80, 15));
        deathScreenBtn.add(new Button("Exit", Button.type.Push, -40, -40, 80, 15));

        this.worldSelectionBtn = new ArrayList<>();
        YamlManager yamlManager = new YamlManager();
        List<String> worldFiles = yamlManager.listSaveFile("worldsave");
        float buttonY = 35, spacing = 12;

        if (worldFiles != null) {
            for (int i = 0; i < worldFiles.size(); i++) {
                worldSelectionBtn.add(new Button(worldFiles.get(i), Button.type.Push, -60, buttonY - i * spacing, 120, 10));
            }
        }
        worldSelectionBtn.add(new Button("Enter Custom Path: ", Button.type.Push, -60, buttonY - worldSelectionBtn.size() * spacing, 120, 10));
        worldSelectionBtn.add(new Button("Back", Button.type.Push, -60, buttonY - (worldSelectionBtn.size() + 1) * spacing, 120, 10));
    }
    
    public void setAudio(Audio audio) { this.audioController = audio; }

    public void updateMenu() {
        boolean isMousePressed = Gdx.input.isTouched();
        boolean isMouseClicked = isMousePressed && !mousePressLastFrame;
        
        // Convert screen mouse to virtual 200x100 coordinates
        float mx = (Gdx.input.getX() - (Gdx.graphics.getWidth() / 2f)) / (Gdx.graphics.getWidth() / 200f);
        float my = ((Gdx.graphics.getHeight() - Gdx.input.getY()) - (Gdx.graphics.getHeight() / 2f)) / (Gdx.graphics.getHeight() / 100f);

        switch (currentMenuState) {
            case MAIN -> updateMain(isMouseClicked, mx, my);
            case WORLD_SELECTION -> updateWorldSelection(isMouseClicked, mx, my);
            case SETTINGS -> updateSettings(isMouseClicked, isMousePressed, mx, my);
            case DEATH_SCREEN -> updateDeathScreen(isMouseClicked, mx, my);
        }
        this.mousePressLastFrame = isMousePressed;
    }

    public void draw(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        uiViewport.apply();
        batch.setProjectionMatrix(uiViewport.getCamera().combined);
        shapeRenderer.setProjectionMatrix(uiViewport.getCamera().combined);

        float sw = Gdx.graphics.getWidth(), sh = Gdx.graphics.getHeight();
        float sx = sw / 200f, sy = sh / 100f;
        float ox = sw / 2f, oy = sh / 2f;
        
        font.getData().setScale(sh / 600f);

        List<Button> currentButtons = switch (currentMenuState) {
            case MAIN -> mainScreenBtn;
            case SETTINGS -> settingsScreenBtn;
            case WORLD_SELECTION -> worldSelectionBtn;
            case DEATH_SCREEN -> deathScreenBtn;
            default -> null;
        };

        if (currentButtons != null) {
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            for (Button b : currentButtons) {
                shapeRenderer.setColor(b.isActive() ? Color.GREEN : Color.LIGHT_GRAY);
                shapeRenderer.rect(b.getX() * sx + ox, b.getY() * sy + oy, b.getWidth() * sx, b.getHeight() * sy);
            }
            if (currentMenuState == MenuState.SETTINGS) {
                shapeRenderer.setColor(Color.GRAY);
                shapeRenderer.rect(volumeSlider.getX() * sx + ox, volumeSlider.getY() * sy + oy + (volumeSlider.getHeight() * sy / 4), volumeSlider.getWidth() * sx, volumeSlider.getHeight() * sy / 2);
                shapeRenderer.setColor(Color.DARK_GRAY);
                shapeRenderer.circle(volumeSlider.getX() * sx + ox + (volumeSlider.getValue() * volumeSlider.getWidth() * sx), volumeSlider.getY() * sy + oy + (volumeSlider.getHeight() * sy / 2), volumeSlider.getHeight() * sy);
            }
            shapeRenderer.end();

            batch.begin();
            for (Button b : currentButtons) {
                b.drawText(batch, font, b.getX() * sx + ox, b.getY() * sy + oy, b.getWidth() * sx, b.getHeight() * sy);
            }
            if (currentMenuState == MenuState.SETTINGS) {
                font.setColor(Color.BLACK);
                font.draw(batch, String.format("%.0f%%", volumeSlider.getValue() * 100), volumeSlider.getX() * sx + ox + volumeSlider.getWidth() * sx + 10, volumeSlider.getY() * sy + oy + volumeSlider.getHeight() * sy);
            }
            batch.end();
        }
    }

    private void updateMain(boolean clicked, float mx, float my) {
        if (!clicked) return;
        for (Button btn : mainScreenBtn) if (btn.contains(mx, my)) {
            switch (btn.getText()) {
                case "Load World" -> currentMenuState = MenuState.WORLD_SELECTION;
                case "Settings" -> currentMenuState = MenuState.SETTINGS;
                case "Exit" -> Gdx.app.exit();
            }
        }
    }

    private void updateSettings(boolean clicked, boolean pressed, float mx, float my) {
        volumeSlider.update(mx, my, pressed);
        Config.VOLUME = volumeSlider.getValue();
        if (audioController != null) audioController.updateVolume();
        if (!clicked) return;
        for (Button btn : settingsScreenBtn) if (btn.contains(mx, my)) {
            switch (btn.getText()) {
                case "Fullscreen" -> { Config.FULLSCREEN = !Config.FULLSCREEN; if (Config.FULLSCREEN) Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode()); else Gdx.graphics.setWindowedMode(Config.DEFAULT_WINDOW_WIDTH, Config.DEFAULT_WINDOW_HEIGHT); btn.setActive(Config.FULLSCREEN); }
                case "Low Graphics" -> { Config.LOW_GRAPHICS = !Config.LOW_GRAPHICS; btn.setActive(Config.LOW_GRAPHICS); }
                case "Back" -> currentMenuState = MenuState.MAIN;
            }
        }
    }

    private void updateWorldSelection(boolean clicked, float mx, float my) {
        if (!clicked) return;
        for (Button btn : worldSelectionBtn) if (btn.contains(mx, my)) {
            if (btn.getText().equals("Back")) currentMenuState = MenuState.MAIN;
            else { resultPath = btn.getText(); lastLoadedPath = resultPath; }
        }
    }

    private void updateDeathScreen(boolean clicked, float mx, float my) {
        if (!clicked) return;
        for (Button btn : deathScreenBtn) if (btn.contains(mx, my)) {
            if (btn.getText().equals("Exit")) Gdx.app.exit();
            if (btn.getText().equals("Restart")) resultPath = lastLoadedPath;
        }
    }

    public void resize(int w, int h) { uiViewport.update(w, h, true); }
    public void updateMenu(MenuState s) { currentMenuState = s; }
    public boolean isFinished() { return resultPath != null; }
    public String getResult() { return resultPath; }
    public void clearResult() { resultPath = null; }
    public MenuState getCurrentMenuState() { return currentMenuState; }
    public void dispose() { font.dispose(); }
}