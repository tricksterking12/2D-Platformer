import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import java.util.HashMap;
import java.util.Map;

public class Audio {

    private Map<String, Music> musicMap = new HashMap<>();
    private Map<String, Sound> soundMap = new HashMap<>();
    private Music currentMusic;

    public void loadMusic(String name, String path) {
        try {
            Music m = Gdx.audio.newMusic(Gdx.files.internal(path));
            musicMap.put(name, m);
        } catch (Exception e) {
            System.err.println("Could not load music: " + path);
        }
    }

    public void loadSound(String name, String path) {
        try {
            Sound s = Gdx.audio.newSound(Gdx.files.internal(path));
            soundMap.put(name, s);
        } catch (Exception e) {
            System.err.println("Could not load sound: " + path);
        }
    }

    public void playMusic(String name) {
        if (currentMusic != null && currentMusic.isPlaying()) {
            if (musicMap.get(name) == currentMusic) return; // Already playing
            currentMusic.stop();
        }

        currentMusic = musicMap.get(name);
        if (currentMusic != null) {
            currentMusic.setVolume(Config.VOLUME);
            currentMusic.setLooping(true);
            currentMusic.play();
        }
    }

    public void playSFX(String name) {
        Sound s = soundMap.get(name);
        if (s != null) {
            s.play(Config.VOLUME);
        }
    }

    public void updateVolume() {
        if (currentMusic != null) {
            currentMusic.setVolume(Config.VOLUME);
        }
    }

    public void dispose() {
        for (Music m : musicMap.values()) m.dispose();
        for (Sound s : soundMap.values()) s.dispose();
    }
}
