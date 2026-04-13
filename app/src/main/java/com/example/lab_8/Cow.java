package com.example.lab_8;

import android.content.Context;
import android.media.MediaPlayer;

public class Cow implements Animal {

    @Override
    public String getName() {
        return "Cow";
    }

    @Override
    public int getImageResource() {
        return R.drawable.cow;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, R.raw.cow);
        mp.start();
        mp.setOnCompletionListener(MediaPlayer::release);
    }
}