/*
 * MIT License
 *
 * Copyright (c) 2021 Ramid Khan
 * Copyright (c) 2026 Wechirok
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package me.wechirok.reniceshot.config;

import com.mojang.blaze3d.systems.RenderSystem;
import me.wechirok.reniceshot.ReniceShot;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.FileUtil;
import net.minecraft.util.Util;
import org.apache.logging.log4j.LogManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Properties;
import java.util.regex.Pattern;

public class Config {

    public static String CUSTOM_FILE_NAME = "huge_%time%";
    public static boolean OVERRIDE_SCREENSHOT_KEY = false;
    public static boolean OVERRIDE_MOD_SCREENSHOTS = false;
    public static boolean HIDE_HUD = false;
    public static boolean SAVE_FILE = true;
    public static int CAPTURE_WIDTH = 3840;
    public static int CAPTURE_HEIGHT = 2160;
    public static int CAPTURE_DELAY = 3;
    public static FileFormat CAPTURE_FILE_FORMAT = FileFormat.PNG;

    private static final Path CONFIG = FabricLoader.getInstance().getConfigDir().resolve("renice-shot.properties");
    private static final String TIME_SAMPLE = Util.getFilenameFormattedDateTime();
    private static final Pattern INVALID_CHARS = Pattern.compile("[\\p{Cntrl}<>:\"/\\\\|?*]");

    static {
        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(CONFIG)) {
            properties.load(reader);
        } catch (NoSuchFileException missing) {
            save();
        } catch (IOException | IllegalArgumentException exception) {
            LogManager.getLogger(ReniceShot.class).warn("Could not read {}", CONFIG, exception);
        }

        String name = properties.getProperty("custom_file_name", CUSTOM_FILE_NAME);
        if (isValidFileName(name)) {
            CUSTOM_FILE_NAME = name;
        }
        OVERRIDE_SCREENSHOT_KEY = Boolean.parseBoolean(properties.getProperty("override_screenshot_key"));
        OVERRIDE_MOD_SCREENSHOTS = Boolean.parseBoolean(properties.getProperty("override_mod_screenshots"));
        HIDE_HUD = Boolean.parseBoolean(properties.getProperty("hide_hud"));
        SAVE_FILE = !"false".equalsIgnoreCase(properties.getProperty("save_file"));
        CAPTURE_WIDTH = readInt(properties, "width", CAPTURE_WIDTH, 1, 65535);
        CAPTURE_HEIGHT = readInt(properties, "height", CAPTURE_HEIGHT, 1, 65535);
        CAPTURE_DELAY = readInt(properties, "delay", CAPTURE_DELAY, 3, Integer.MAX_VALUE);
        String format = properties.getProperty("file_format", CAPTURE_FILE_FORMAT.name());
        try {
            CAPTURE_FILE_FORMAT = FileFormat.valueOf(format.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            LogManager.getLogger(ReniceShot.class).warn("Unknown screenshot format {}", format);
        }
    }

    private static int readInt(Properties properties, String key, int fallback, int min, int max) {
        try {
            int value = Integer.parseInt(properties.getProperty(key, Integer.toString(fallback)));
            return value >= min && value <= max ? value : fallback;
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    public static int maxCaptureSize() {
        return Math.min(65535, RenderSystem.getDevice().getDeviceInfo().limits().maxTextureSize());
    }

    static boolean isValidFileName(String name) {
        return !name.isBlank() && !INVALID_CHARS.matcher(name).find() && FileUtil.isPathPartPortable(name)
                && name.replace("%time%", TIME_SAMPLE).length() + CAPTURE_FILE_FORMAT.extension().length() <= 255;
    }

    public static String screenshotName(String time, String world) {
        String safeWorld = world == null ? "no_world" : INVALID_CHARS.matcher(world).replaceAll("_");
        String name = CUSTOM_FILE_NAME.replace("%time%", time).replace("%world%", safeWorld);
        return FileUtil.isPathPartPortable(name) ? name : "_" + name;
    }

    static void save() {
        Properties properties = new Properties();
        properties.put("custom_file_name", Config.CUSTOM_FILE_NAME);
        properties.put("override_screenshot_key", String.valueOf(Config.OVERRIDE_SCREENSHOT_KEY));
        properties.put("override_mod_screenshots", String.valueOf(Config.OVERRIDE_MOD_SCREENSHOTS));
        properties.put("hide_hud", String.valueOf(Config.HIDE_HUD));
        properties.put("save_file", String.valueOf(Config.SAVE_FILE));
        properties.put("width", String.valueOf(Config.CAPTURE_WIDTH));
        properties.put("height", String.valueOf(Config.CAPTURE_HEIGHT));
        properties.put("delay", String.valueOf(Config.CAPTURE_DELAY));
        properties.put("file_format", String.valueOf(Config.CAPTURE_FILE_FORMAT));

        try {
            writeConfig(properties);
        } catch (IOException exception) {
            LogManager.getLogger(ReniceShot.class).error("Could not save {}", CONFIG, exception);
        }
    }

    private static void writeConfig(Properties properties) throws IOException {
        Path temp = Files.createTempFile(CONFIG.getParent(), "renice-shot", ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(temp)) {
                properties.store(writer, "Renice Shot screenshot config");
            }
            try {
                Files.move(temp, CONFIG, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temp, CONFIG, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
