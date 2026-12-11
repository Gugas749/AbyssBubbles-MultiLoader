package com.gugas749.abyssbubbles.platform.services;

public interface IPlatformHelper {
    String getPlatformName();

    boolean isDevelopmentEnvironment();

    /** "development" or "production" */
    default String getEnvironmentName() {
        if (isDevelopmentEnvironment()) {
            return "development";
        }
        return "production";
    }
}
