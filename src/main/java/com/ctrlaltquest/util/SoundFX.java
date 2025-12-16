package com.ctrlaltquest.util;

import javafx.scene.media.AudioClip;

public class SoundFX {

    private static final AudioClip hover =
        new AudioClip(
            SoundFX.class
                .getResource("/sounds/hover.wav")
                .toExternalForm()
        );

    public static void playHover() {
        hover.play(0.5);
    }
}
