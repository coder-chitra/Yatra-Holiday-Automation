package com.yatra.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.yatra.models.HolidayPackage;
import com.yatra.utils.ConfigReader;

/**
 * Search results listing - reads name, itinerary and price of each package.
 */
public class HolidayResultsPage extends BasePage {

    // ---------- Locators ----------
    private final By packageNames = By.xpath("//div[@class='packages-container']/descendant::p[@class='package-name']/a");
    private final By packageItineraries = By.xpath("//div[@class='packages-container']/descendant::div[@class='package-destinations']");
    private final By packagePrices = By.xpath("//div[@class='pricing-box']/descendant::span[@class='amount']");

    public HolidayResultsPage(WebDriver driver) {
        super(driver);
    }

    /** Results take a while to load, so this uses a longer wait than the default. */
    public HolidayResultsPage waitForResults() {
        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("results.wait")))
                .until(ExpectedConditions.numberOfElementsToBeMoreThan(packageNames, 0));
        return this;
    }

    /**
     * Returns up to {@code limit} packages. If the site shows fewer results,
     * returns what is available instead of throwing IndexOutOfBoundsException.
     */
    public List<HolidayPackage> getTopPackages(int limit) {
        waitForResults();

        List<WebElement> names = driver.findElements(packageNames);
        List<WebElement> itineraries = driver.findElements(packageItineraries);
        List<WebElement> prices = driver.findElements(packagePrices);

        int count = Math.min(limit, Math.min(names.size(), Math.min(itineraries.size(), prices.size())));

        List<HolidayPackage> packages = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            packages.add(new HolidayPackage(
                    i + 1,
                    names.get(i).getText().trim(),
                    itineraries.get(i).getText().trim(),
                    prices.get(i).getText().trim()));
        }
        return packages;
    }
}
