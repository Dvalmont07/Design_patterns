package com.designpatterns.prototype;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Button {
    private String color;
    private String text;
    private int height;
    private int width;
    private List<String> metadata;


    public Button(String color, String text, int height, int width, List<String> metadata) {
        this.color = color;
        this.text = text;
        this.height = height;
        this.width = width;
        this.metadata = metadata;
    }
    public Button copy() {
        return new Button(this.color, this.text, this.height, this.width, this.metadata);
    }

}
