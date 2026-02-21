package com.designpatterns.singleton;

class SystemConfigSingleton {
    private static SystemConfigSingleton instance;
    private static String configValue = "default";

    private SystemConfigSingleton() {
    }

    public static SystemConfigSingleton getInstance() {
        if (instance == null) {
            instance = new SystemConfigSingleton();
        }
        return instance;
    }
    public String getConfigValue() {
        return configValue;
    }

}