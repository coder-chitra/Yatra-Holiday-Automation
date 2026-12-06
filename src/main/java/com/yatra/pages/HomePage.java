package com.yatra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.yatra.utils.ConfigReader;

/**
 * Yatra.com landing page.
 */
public class HomePage extends BasePage {

    // ---------- Locators ----------
    private final By holidaysTab = By.id("simple-tab-2");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ---------- Actions ----------
    public HomePage open() {
        driver.get(ConfigReader.get("base.url"));
        return this;
    }

    /** Clicks the Holidays tab and returns the holiday search section. */
    public HolidaySearchPage goToHolidays() {
        click(holidaysTab);
        return new HolidaySearchPage(driver);
    }
}
