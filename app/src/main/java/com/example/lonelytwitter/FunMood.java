package com.example.lonelytwitter;

import java.util.Date;

public class FunMood extends Mood {

    // Constructor 1: default date
    public FunMood() {
        super();
    }

    // Constructor 2: date provided
    public FunMood(Date date) {
        super(date);
    }

    @Override
    public String getMood() {
        return "Happy";
    }
}
