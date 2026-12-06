package com.yatra.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import com.yatra.models.HolidayPackage;

/**
 * Saves scraped packages to a CSV file (opens directly in Excel).
 */
public final class CsvExporter {

    private CsvExporter() {
    }

    public static Path export(List<HolidayPackage> packages, String fileName) throws IOException {
        Path dir = Paths.get(ConfigReader.get("output.dir"));
        Files.createDirectories(dir);
        Path file = dir.resolve(fileName);

        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(file, StandardCharsets.UTF_8))) {
            writer.println("Rank,Package Name,Itinerary,Price (Rs.)");
            for (HolidayPackage p : packages) {
                writer.println(p.getRank() + ","
                        + escape(p.getName()) + ","
                        + escape(p.getItinerary()) + ","
                        + p.getPriceValue());
            }
        }
        return file;
    }

    private static String escape(String value) {
        String clean = value.replace("\n", " | ").replace("\"", "\"\"");
        return "\"" + clean + "\"";
    }
}
