package com.example.lab_8;

import android.content.Context;
import android.media.MediaPlayer;

public class Dog implements Animal {

    @Override
    public String getName() {
        return "Dog";
    }

    @Override
    public int getImageResource() {
        return R.drawable.dog;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, R.raw.dog);
        mp.start();
        mp.setOnCompletionListener(MediaPlayer::release);
    }
}