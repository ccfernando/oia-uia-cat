import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundAdapter {

    private Clip clip;

    /**
     * Loads an audio file into the clip.
     *
     * @param soundFilePath Path to the audio file (e.g., .wav format)
     * @throws IOException If the file cannot be read
     * @throws UnsupportedAudioFileException If the file format is not supported
     * @throws LineUnavailableException If a clip line is not available
     */
    public void load(String soundFilePath) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        File soundFile = new File(soundFilePath);
        if (!soundFile.exists()) {
            throw new IOException("Audio file not found: " + soundFilePath);
        }

        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile)) {
            clip = AudioSystem.getClip();
            clip.open(audioStream);
        }
    }

    /**
     * Plays the loaded audio file from the beginning.
     */
    public void play() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        }
    }

    /**
     * Stops the currently playing audio.
     */
    public void stop() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }

    /**
     * Loops the audio indefinitely or a given number of times.
     * @param count Number of times to loop. Use Clip.LOOP_CONTINUOUSLY for infinite loop.
     */
    public void loop(int count) {
        if (clip != null) {
            clip.loop(count);
        }
    }

    /**
     * Releases resources used by the clip.
     */
    public void close() {
        if (clip != null) {
            clip.close();
        }
    }
}
