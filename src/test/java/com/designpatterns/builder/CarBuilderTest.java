package com.designpatterns.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CarBuilderTest {

    @Test
    void build_should_return_success() {
        Car car = Car.builder()
                .brand("Toyota")
                .model("Corolla")
                .year(2023)
                .build();

        assertEquals("Toyota", car.getBrand());
        assertEquals("Corolla", car.getModel());
        assertEquals(2023, car.getYear());
    }

    @Test
    void build_with_default_brand_should_return_success() {
        Car car = Car.builder()
                .build();

        assertEquals("Honda", car.getBrand());
    }

}
