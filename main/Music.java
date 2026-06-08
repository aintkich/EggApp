package main;

import java.io.File;
import javax.sound.sampled.*;

public class Music {

    private static Clip clip;

    private static boolean muted = false;

    public static void playMusic(String path) {

        try {

            if (clip != null && clip.isRunning()) {
                return;
            }

            File musicPath = new File(path);

            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(musicPath);

            clip = AudioSystem.getClip();

            clip.open(audioStream);

            clip.loop(Clip.LOOP_CONTINUOUSLY);

            clip.start();

        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =========================
    // TOGGLE MUTE
    // =========================

    public static void toggleMute() {

        if (clip == null) return;

        BooleanControl muteControl =
                (BooleanControl) clip.getControl(
                        BooleanControl.Type.MUTE
                );

        muted = !muted;

        muteControl.setValue(muted);
    }

    // =========================
    // CHECK IF MUTED
    // =========================

    public static boolean isMuted() {

        return muted;
    }
}