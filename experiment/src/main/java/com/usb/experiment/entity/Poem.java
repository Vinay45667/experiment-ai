package com.usb.experiment.entity;

import lombok.Data;

@Data
public class Poem {
    String title;
    String content;
    String genre;
    String theme;

    public Poem(String title, String content, String genre, String theme) {
        this.title = title;
        this.content = content;
        this.genre = genre;
        this.theme = theme;
    }
}
