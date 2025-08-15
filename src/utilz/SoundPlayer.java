package utilz;

import javax.sound.sampled.*;
import java.io.InputStream;
import java.io.BufferedInputStream;

public class SoundPlayer {

    private static Clip loopedClip;

    
    public static void playSound(String fileName) {
        try {
            InputStream audioSrc = SoundPlayer.class.getResourceAsStream("/" + fileName);
            InputStream bufferedIn = new BufferedInputStream(audioSrc);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void playLoopedSound(String fileName) {
        try {
            InputStream audioSrc = SoundPlayer.class.getResourceAsStream("/" + fileName);
            InputStream bufferedIn = new BufferedInputStream(audioSrc);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);

            loopedClip = AudioSystem.getClip();
            loopedClip.open(audioStream);
            loopedClip.loop(Clip.LOOP_CONTINUOUSLY);
            loopedClip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void stopLoopedSound() {
        if (loopedClip != null && loopedClip.isRunning()) {
            loopedClip.stop();
            loopedClip.close();
        }
    }
}
