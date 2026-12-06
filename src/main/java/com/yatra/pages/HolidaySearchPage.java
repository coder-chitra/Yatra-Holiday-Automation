package com.yatra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Holidays search form: Depart From, Going To, Month and Search button.
 */
public class HolidaySearchPage extends BasePage {

    // ---------- Locators ----------
    private final By departFromField = By.xpath("//p[text()='Depart From']");
    private final By goingToField = By.xpath("//p[text()='Going To']");
    private final By locationInput = By.id("input-with-icon-adornment");
    private final By selectMonthField = By.xpath("//div[text()='Select Month']");
    private final By searchButton = By.xpath("//button[text()='Search']");

    // Dynamic locators - built from test data
    private By citySuggestion(String city) {
        return By.xpath("//li/descendant::div[text()='" + city + "']");
    }

    private By monthOption(String monthYear) {
        return By.xpath("//li[@data-value='" + monthYear + "']");
    }

    public HolidaySearchPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Actions ----------
    public HolidaySearchPage selectDepartFrom(String city) {
        click(departFromField);
        type(locationInput, city);
        click(citySuggestion(city));
        return this;
    }

    public HolidaySearchPage selectGoingTo(String destination) {
        click(goingToField);
        type(locationInput, destination);
        click(citySuggestion(destination));
        return this;
    }

    /** @param monthYear format shown on the site, e.g. "Jan 2027" */
    public HolidaySearchPage selectMonth(String monthYear) {
        click(selectMonthField);
        click(monthOption(monthYear));
        return this;
    }

    public HolidayResultsPage clickSearch() {
        click(searchButton);
        return new HolidayResultsPage(driver);
    }

    /** Full search flow in one call. */
    public HolidayResultsPage searchPackages(String from, String to, String monthYear) {
        return selectDepartFrom(from)
                .selectGoingTo(to)
                .selectMonth(monthYear)
                .clickSearch();
    }
}
