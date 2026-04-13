package com.example.lab_8;

import android.content.Context;

public interface Animal {
    String getName();
    int getImageResource();
    void makeSound(Context context);
}