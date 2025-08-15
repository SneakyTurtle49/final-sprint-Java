package com.gym.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Objects;

public class Logger {
    private static String filePath = "gym-log.txt";

    public static void setFilePath(String path) {
        if (path != null && !path.isBlank()) filePath = path;
    }

    public static void info(String msg) { write("INFO", msg, null); }
    public static void warn(String msg) { write("WARN", msg, null); }
    public static void error(String msg, Throwable t) { write("ERROR", msg, t); }

    private static synchronized void write(String level, String msg, Throwable t) {
        try (FileWriter fw = new FileWriter(filePath, true)) {
            fw.write(LocalDateTime.now() + " [" + level + "] " + Objects.toString(msg, "") + "\n");
            if (t != null) {
                fw.write("  " + t.getClass().getName() + ": " + t.getMessage() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Logger failed: " + e.getMessage());
        }
    }
}
