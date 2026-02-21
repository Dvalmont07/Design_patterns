package com.designpatterns.prototype;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class ButtonTest {
    @Test
    void testCopy() {
        List<String> metadata = List.of("metadata1", "metadata2");
        List<String> metadata2 = List.of("metadata3", "metadata4");
        Button button = new Button("red", "danger", 50, 100, metadata);
        Button buttonCopy = button.copy();
        buttonCopy.setColor("blue");
        buttonCopy.setMetadata(metadata2);  
        assertEquals("red", button.getColor());
        assertEquals("blue", buttonCopy.getColor());
        assertEquals("metadata1", button.getMetadata().get(0));
        assertEquals("metadata3", buttonCopy.getMetadata().get(0));
       }
}
