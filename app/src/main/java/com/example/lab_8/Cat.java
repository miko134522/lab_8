package com.example.lab_8;

import android.content.Context;
import android.media.MediaPlayer;

public class Cat implements Animal {

    @Override
    public String getName() {
        return "Cat";
    }

    @Override
    public int getImageResource() {
        return R.drawable.cat;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, R.raw.cat);
        mp.start();
        mp.setOnCompletionListener(MediaPlayer::release);
    }
}