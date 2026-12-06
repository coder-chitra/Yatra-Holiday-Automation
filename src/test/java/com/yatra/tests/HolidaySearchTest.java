package com.yatra.tests;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.yatra.models.HolidayPackage;
import com.yatra.pages.HomePage;
import com.yatra.utils.ConfigReader;
import com.yatra.utils.CsvExporter;

public class HolidaySearchTest extends BaseTest {

    /** Add more rows here to run the same flow for other routes/months. */
    @DataProvider(name = "holidaySearchData")
    public Object[][] holidaySearchData() {
        return new Object[][] {
                { "Pune", "Kerala", "Jan 2027" },
        };
    }

    @Test(dataProvider = "holidaySearchData",
          description = "Search holiday packages and verify top results show name, itinerary and price")
    public void verifyTopHolidayPackages(String from, String to, String monthYear) throws IOException {
        int topN = ConfigReader.getInt("top.results");

        List<HolidayPackage> packages = new HomePage(driver())
                .open()
                .goToHolidays()
                .searchPackages(from, to, monthYear)
                .getTopPackages(topN);

        // ---- Print results ----
        System.out.println("\nTop " + packages.size() + " holiday packages: " + from + " -> " + to + " (" + monthYear + ")");
        System.out.println("-----------------------------------------------");
        packages.forEach(p -> {
            System.out.println(p);
            System.out.println("-----------------------------------------------");
        });

        // ---- Save results ----
        String fileName = String.format("packages_%s_to_%s_%s.csv", from, to, monthYear.replace(" ", ""));
        Path csv = CsvExporter.export(packages, fileName);
        System.out.println("Results saved to: " + csv.toAbsolutePath());

        // ---- Validations ----
        Assert.assertFalse(packages.isEmpty(), "No holiday packages were displayed for " + from + " -> " + to);

        SoftAssert soft = new SoftAssert();
        for (HolidayPackage p : packages) {
            soft.assertFalse(p.getName().isEmpty(), "Package #" + p.getRank() + " has no name");
            soft.assertFalse(p.getItinerary().isEmpty(), "Package #" + p.getRank() + " has no itinerary");
            soft.assertTrue(p.getPriceValue() > 0, "Package #" + p.getRank() + " has invalid price: " + p.getPrice());
        }
        soft.assertAll();
    }
}
