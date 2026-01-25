import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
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
        // UI Virtual resolution: 1280x720 for sharper text
        uiViewport = new FitViewport(1280, 720);
        
        font = new BitmapFont();
        // Improve font quality
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        font.getData().setScale(1.5f);

        mainScreenBtn = new ArrayList<>();
        settingsScreenBtn = new ArrayList<>();
        deathScreenBtn = new ArrayList<>();

        // Logic units (1280x720) - Coordinates centered at 0,0
        float btnW = 400, btnH = 80;
        mainScreenBtn.add(new Button("Load World", Button.type.Push, -200, 100, btnW, btnH));
        mainScreenBtn.add(new Button("New World", Button.type.Push, -200, 0, btnW, btnH));
        mainScreenBtn.add(new Button("Settings", Button.type.Push, -200, -100, btnW, btnH));
        mainScreenBtn.add(new Button("Exit", Button.type.Push, -200, -200, btnW, btnH));

        Button settingsFullScreen = new Button("Fullscreen", Button.type.Toggle, -200, 120, 180, 80);
        settingsFullScreen.setActive(Config.FULLSCREEN);
        Button settingsLowGraphics = new Button("Low Graphics", Button.type.Toggle, 20, 120, 180, 80);
        settingsLowGraphics.setActive(Config.LOW_GRAPHICS);
        settingsScreenBtn.add(settingsFullScreen);
        settingsScreenBtn.add(settingsLowGraphics);
        settingsScreenBtn.add(new Button("Back", Button.type.Push, -200, -200, 400, 80));
        
        volumeSlider = new Slider(20, 0, 180, 30, Config.VOLUME);
        
        deathScreenBtn.add(new Button("Restart", Button.type.Push, -200, 0, 400, 80));
        deathScreenBtn.add(new Button("Exit", Button.type.Push, -200, -200, 400, 80));

        this.worldSelectionBtn = new ArrayList<>();
        YamlManager yamlManager = new YamlManager();
        List<String> worldFiles = yamlManager.listSaveFile("worldsave");
        float buttonY = 140, spacing = 48;

        if (worldFiles != null) {
            for (int i = 0; i < worldFiles.size(); i++) {
                worldSelectionBtn.add(new Button(worldFiles.get(i), Button.type.Push, -240, buttonY - i * spacing, 480, 40));
            }
        }
        worldSelectionBtn.add(new Button("Enter Custom Path: ", Button.type.Push, -240, buttonY - worldSelectionBtn.size() * spacing, 480, 40));
        worldSelectionBtn.add(new Button("Back", Button.type.Push, -240, buttonY - (worldSelectionBtn.size() + 1) * spacing, 480, 40));
    }
    
    public void setAudio(Audio audio) { this.audioController = audio; }

    public void updateMenu() {
        boolean isMousePressed = Gdx.input.isTouched();
        boolean isMouseClicked = isMousePressed && !mousePressLastFrame;
        
        Vector3 mousePos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
        uiViewport.unproject(mousePos);

        switch (currentMenuState) {
            case MAIN -> updateMain(isMouseClicked, mousePos.x, mousePos.y);
            case WORLD_SELECTION -> updateWorldSelection(isMouseClicked, mousePos.x, mousePos.y);
            case SETTINGS -> updateSettings(isMouseClicked, isMousePressed, mousePos.x, mousePos.y);
            case DEATH_SCREEN -> updateDeathScreen(isMouseClicked, mousePos.x, mousePos.y);
        }
        this.mousePressLastFrame = isMousePressed;
    }

    public void draw(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        uiViewport.apply();
        batch.setProjectionMatrix(uiViewport.getCamera().combined);
        shapeRenderer.setProjectionMatrix(uiViewport.getCamera().combined);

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
                shapeRenderer.rect(b.getX(), b.getY(), b.getWidth(), b.getHeight());
            }
            if (currentMenuState == MenuState.SETTINGS) {
                shapeRenderer.setColor(Color.GRAY);
                shapeRenderer.rect(volumeSlider.getX(), volumeSlider.getY() + (volumeSlider.getHeight() / 4), volumeSlider.getWidth(), volumeSlider.getHeight() / 2);
                shapeRenderer.setColor(Color.DARK_GRAY);
                shapeRenderer.circle(volumeSlider.getX() + (volumeSlider.getValue() * volumeSlider.getWidth()), volumeSlider.getY() + (volumeSlider.getHeight() / 2), volumeSlider.getHeight());
            }
            shapeRenderer.end();

            batch.begin();
            for (Button b : currentButtons) b.drawText(batch, font, b.getX(), b.getY(), b.getWidth(), b.getHeight());
            if (currentMenuState == MenuState.SETTINGS) {
                font.setColor(Color.BLACK);
                font.draw(batch, String.format("%.0f%%", volumeSlider.getValue() * 100), volumeSlider.getX() + volumeSlider.getWidth() + 10, volumeSlider.getY() + volumeSlider.getHeight());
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

    public void resize(int w, int h) { uiViewport.update(w, h); }
    public void updateMenu(MenuState s) { currentMenuState = s; }
    public boolean isFinished() { return resultPath != null; }
    public String getResult() { return resultPath; }
    public void clearResult() { resultPath = null; }
    public MenuState getCurrentMenuState() { return currentMenuState; }
    public void dispose() { font.dispose(); }
}