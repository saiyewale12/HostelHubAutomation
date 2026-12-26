package com.hostelhub.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Centralized configuration loader for HostelHub UI Automation.
 * Resolution priority (highest to lowest):
 *   1. JVM system property (-Dkey=value or camelCase variant)
 *   2. Environment variable (HOSTELHUB_<KEY> or <KEY>)
 *   3. src/test/resources/config.properties
 *   4. Provided default value
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                PROPERTIES.load(input);
            } else {
                throw new IllegalStateException("Could not find " + CONFIG_FILE + " on test classpath.");
            }
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to load " + CONFIG_FILE, ex);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        return get(key, null);
    }

    public static String get(String key, String defaultValue) {
        String sysVal = System.getProperty(key);
        if (sysVal != null && !sysVal.isBlank()) {
            return sysVal.trim();
        }

        String camelSysKey = toCamelCase(key);
        String camelSysVal = System.getProperty(camelSysKey);
        if (camelSysVal != null && !camelSysVal.isBlank()) {
            return camelSysVal.trim();
        }

        String envKey = "HOSTELHUB_" + key.toUpperCase().replace('.', '_');
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isBlank()) {
            return envVal.trim();
        }

        String rawEnvVal = System.getenv(key.toUpperCase().replace('.', '_'));
        if (rawEnvVal != null && !rawEnvVal.isBlank()) {
            return rawEnvVal.trim();
        }

        String propVal = PROPERTIES.getProperty(key);
        if (propVal != null && !propVal.isBlank()) {
            return propVal.trim();
        }

        return defaultValue;
    }

    public static int getInt(String key, int defaultValue) {
        String val = get(key);
        if (val == null || val.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String val = get(key);
        if (val == null || val.isBlank()) {
            return defaultValue;
        }
        return Boolean.parseBoolean(val);
    }

    public static String getBaseUrl() {
        String url = get("base.url", "https://hostelhub-flax-eight.vercel.app");
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public static String getApiBaseUrl() {
        String url = get("api.base.url", "https://hostelhub-flax-eight.vercel.app");
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public static String getBrowser() {
        return get("browser", "chrome").toLowerCase();
    }

    public static boolean isHeadless() {
        return getBoolean("headless", false);
    }

    public static boolean shouldMaximize() {
        return getBoolean("window.maximize", true);
    }

    public static int getExplicitTimeoutSeconds() {
        return getInt("timeout.explicit", 45);
    }

    public static int getPageLoadTimeoutSeconds() {
        return getInt("timeout.page.load", 60);
    }

    public static int getScriptTimeoutSeconds() {
        return getInt("timeout.script", 30);
    }

    public static long getActionDelayMs() {
        return Math.max(0, getInt("delay.action.ms", 600));
    }

    public static long getNavigationDelayMs() {
        return Math.max(0, getInt("delay.navigation.ms", 1200));
    }

    public static long getBetweenTestsDelayMs() {
        return Math.max(0, getInt("delay.between.tests.ms", 1500));
    }

    public static boolean isRenderWarmupEnabled() {
        return getBoolean("render.warmup.enabled", true);
    }

    public static boolean isWriteTestsEnabled() {
        return getBoolean("enable.write.tests", false);
    }

    public static boolean captureScreenshotOnPass() {
        return getBoolean("capture.screenshot.on.pass", false);
    }

    public static boolean captureScreenshotOnFailure() {
        return getBoolean("capture.screenshot.on.failure", true);
    }

    public static int getMaxRetryCount() {
        return getInt("retry.max.count", 0);
    }

    public static String getSignupDefaultPassword() {
        return get("signup.default.password", "QaTest!2026");
    }

    public static String getSuperAdminEmail() {
        return get("superadmin.email", "superadmin@gmail.com");
    }

    public static String getSuperAdminPassword() {
        return get("superadmin.password");
    }

    public static String getAdminEmail() {
        return get("admin.email", "admin@gmail.com");
    }

    public static String getAdminPassword() {
        return get("admin.password");
    }

    public static String getOwnerEmail() {
        return get("owner.email");
    }

    public static String getOwnerPassword() {
        return get("owner.password");
    }

    public static String getWardenEmail() {
        return get("warden.email");
    }

    public static String getWardenPassword() {
        return get("warden.password");
    }

    public static String getStudentEmail() {
        return get("student.email");
    }

    public static String getStudentPassword() {
        return get("student.password");
    }

    private static String toCamelCase(String dotted) {
        StringBuilder sb = new StringBuilder();
        boolean upperNext = false;
        for (char c : dotted.toCharArray()) {
            if (c == '.') {
                upperNext = true;
            } else if (upperNext) {
                sb.append(Character.toUpperCase(c));
                upperNext = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
