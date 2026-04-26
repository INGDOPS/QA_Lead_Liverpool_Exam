package com.liverpool.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtil() {}

    public static Path takeScreenshot(WebDriver driver, String name) {
        try {
            Files.createDirectories(Paths.get("screenshots"));
            String cleanName = name.replaceAll("[^a-zA-Z0-9_-]", "_");
            Path destination = Paths.get("screenshots", FORMATTER.format(LocalDateTime.now()) + "_" + cleanName + ".png");
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
            return destination;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to capture screenshot", e);
        }
    }
}
