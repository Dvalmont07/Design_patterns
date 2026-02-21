package com.designpatterns.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SystemConfigSingletonTest {
    @Test
    void testGetInstance() {
        var sampleA = SystemConfigSingleton.getInstance();
        var sampleB = SystemConfigSingleton.getInstance();
        assertEquals(sampleA, sampleB);
        assertEquals("default", sampleA.getConfigValue());
        assertEquals("default", sampleB.getConfigValue());
    }
}
