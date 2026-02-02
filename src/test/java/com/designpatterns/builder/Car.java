package com.designpatterns.builder;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder(toBuilder = true)
@ToString
public class Car {
    @Builder.Default
    private final String brand = "Honda";
    private String model;
    private int year;
}
