import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class Audio {

    //States
    private Menu.MenuState lastMenuState = null;
    private Start.GameState lastGameState = null;

    //Maps to store clips by name
    private Map<String, Clip> sounds = new HashMap<>();
    private Clip currentMusic;

    public void load (String name, String path) {
        try {
            URL url = getClass().getResource(path);
            AudioInputStream ais = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(ais);
            sounds.put(name, clip);
        } catch (Exception e) {
            System.err.println("Could not load: " + path);
        }
    }

    public void updateState(Start.GameState newGameState, Menu.MenuState newMenuState) {

        //check for any changes
        if (newGameState == lastGameState && newMenuState == lastMenuState) {

            String trackToPlay = "";

            //check to see if in game or menu
            if (newGameState != Start.GameState.MENU) {
                //In Game

                //decide on what track to play
                switch (newGameState) {
                    case IN_GAME:               trackToPlay = "game_theme";  break;
                    case DEAD: ;                trackToPlay = "death_theme"; break;
                }
            } else {
                //In Menu

                switch (newMenuState) {
                    case MAIN:                  trackToPlay = "menu_theme"; break;
                    case GETTING_CUSTOM_PATH:   trackToPlay = "menu_theme"; break;
                    case WORLD_SELECTION:       trackToPlay = "menu_theme"; break;
                    case SETTINGS:              trackToPlay = "menu_theme"; break;
                    case GENERATING_WORLD:      trackToPlay = "menu_theme"; break;
                    case DEATH_SCREEN:          trackToPlay = "death_theme"; break;
                }
            }

            //Switch Music
            playBackgroundMusic(trackToPlay);

            //update last state
            lastGameState = newGameState;
            lastMenuState = newMenuState;

        }

    }

    private void playBackgroundMusic(String name) {

        //stop any current music
        if (currentMusic != null && currentMusic.isRunning()) {
            currentMusic.stop();
        }

        currentMusic = sounds.get(name);

        if (currentMusic != null) {
            currentMusic.setFramePosition(0);
            currentMusic.loop(Clip.LOOP_CONTINUOUSLY);
        }

    }

    public void playSFX(String name) {
        Clip clip = sounds.get(name);
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        }
    }

}
