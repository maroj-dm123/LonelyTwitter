package com.example.lonelytwitter;

import java.util.Date;

public class ImportantTweet extends Tweet {

    // Constructor 1: message only
    public ImportantTweet(String message) {
        super(message);
    }

    // Constructor 2: date + message
    public ImportantTweet(Date date, String message) {
        super(date, message);
    }

    // Override abstract method from Tweet
    @Override
    public Boolean isImportant() {
        return Boolean.TRUE;
    }
}