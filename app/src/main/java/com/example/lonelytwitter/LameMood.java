package com.example.lonelytwitter;

import java.util.Date;

public class LameMood extends Mood {

    // Constructor 1: default date
    public LameMood() {
        super();
    }

    // Constructor 2: date provided
    public LameMood(Date date) {
        super(date);
    }

    @Override
    public String getMood() {
        return "Sad";
    }
}
