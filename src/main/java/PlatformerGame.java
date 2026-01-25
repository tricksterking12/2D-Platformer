import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class PlatformerGame extends ApplicationAdapter {
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private World world;
    private Menu menu;
    private Hud hud;
    private Audio audio;
    private Viewport viewport;

    public enum GameState {
        MENU,
        IN_GAME,
        DEAD,
        WIN
    }

    private GameState currentState = GameState.MENU;

    @Override
    public void create() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        shapeRenderer.setAutoShapeType(true);
        viewport = new FitViewport(500, 250); // Massive zoom out
        
        world = new World(viewport.getCamera());
        menu = new Menu();
        hud = new Hud();
        audio = new Audio();

        menu.setAudio(audio);

        // Load Audio
        audio.loadMusic("menu_theme", "data/audio/menu.wav");
        audio.loadMusic("game_theme", "data/audio/game.wav");
        audio.loadMusic("death_theme", "data/audio/death.wav");
        audio.loadMusic("win_theme", "data/audio/win.wav");
        
        audio.playMusic("menu_theme");
    }

    @Override
    public void render() {
        // Clear Screen
        Gdx.gl.glClearColor(0.5f, 0.7f, 1.0f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        switch (currentState) {
            case MENU -> {
                menu.updateMenu();
                menu.draw(batch, shapeRenderer);
                if (menu.isFinished()) {
                    world.loadLevel(menu.getResult());
                    menu.clearResult();
                    currentState = GameState.IN_GAME;
                    audio.playMusic("game_theme");
                }
            }
            case IN_GAME -> {
                world.update();
                world.draw(batch, shapeRenderer);
                
                hud.update(world.player, Gdx.graphics.getFramesPerSecond());
                
                // HUD uses screen coordinates or its own viewport
                batch.begin();
                hud.draw(batch, world.player);
                batch.end();

                if (!world.checkIsAlive()) {
                    currentState = GameState.DEAD;
                    menu.updateMenu(Menu.MenuState.DEATH_SCREEN);
                    audio.playMusic("death_theme");
                }
                if (world.checkGoal()) {
                    currentState = GameState.WIN;
                    audio.playMusic("win_theme");
                }
            }
            case DEAD -> {
                menu.updateMenu();
                menu.draw(batch, shapeRenderer);
                if (menu.isFinished()) {
                    world.loadLevel(menu.getResult());
                    menu.clearResult();
                    currentState = GameState.IN_GAME;
                    audio.playMusic("game_theme");
                }
            }
            case WIN -> {
                // Win screen logic
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        menu.resize(width, height);
        hud.resize(width, height);
    }

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        world.dispose();
        menu.dispose();
        hud.dispose();
        audio.dispose();
    }
}