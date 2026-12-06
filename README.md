# Yatra Holiday Package Search – Selenium POM Framework

End-to-end UI automation of the **Holidays** search flow on [Yatra.com](https://www.yatra.com), built with **Selenium 4 + Java + TestNG** using the **Page Object Model**.

## What it does
1. Opens Yatra.com and switches to the **Holidays** tab
2. Selects **Depart From** (Pune) and **Going To** (Kerala)
3. Selects the travel month (Jan 2027) and clicks **Search**
4. Waits for the results and extracts the **name, itinerary and price** of the top 10 packages
5. Prints them to the console, saves them to a CSV file, and validates that every package has a name, an itinerary and a valid price
6. Takes a screenshot automatically if the test fails

## Tech stack
Java 11+ · Selenium 4 · TestNG · Maven · Page Object Model

## Project structure
```
yatra-holiday-automation
├── pom.xml
├── testng.xml
└── src
    ├── main
    │   ├── java/com/yatra
    │   │   ├── base/DriverFactory.java        # browser setup (Chrome/Edge/Firefox, headless)
    │   │   ├── pages
    │   │   │   ├── BasePage.java              # common click/type/wait helpers
    │   │   │   ├── HomePage.java              # Yatra home + Holidays tab
    │   │   │   ├── HolidaySearchPage.java     # From / To / Month / Search
    │   │   │   └── HolidayResultsPage.java    # reads package listings
    │   │   ├── models/HolidayPackage.java     # name, itinerary, price
    │   │   └── utils
    │   │       ├── ConfigReader.java          # reads config.properties
    │   │       ├── CsvExporter.java           # saves results to CSV
    │   │       └── ScreenshotUtil.java
    │   └── resources/config.properties
    └── test/java/com/yatra
        ├── tests
        │   ├── BaseTest.java                  # setUp / tearDown
        │   └── HolidaySearchTest.java         # data-driven test
        └── listeners/TestListener.java        # screenshot on failure
```

## How to run
```bash
mvn clean test                              # default: Chrome, from config.properties
mvn clean test -Dbrowser=edge               # another browser
mvn clean test -Dheadless=true              # no browser window
```
In Eclipse/IntelliJ: right-click `testng.xml` → **Run As → TestNG Suite**.

To search other routes, add rows to the `@DataProvider` in `HolidaySearchTest`:
```java
{ "Mumbai", "Goa", "Feb 2027" },
```

## Output
- Console: ranked list of packages
- `output/packages_Pune_to_Kerala_Jan2027.csv`
- `screenshots/` (only on failure)

## Design highlights
- **Page Object Model** – locators and actions live in page classes; tests only describe the flow
- **Method chaining** (fluent pages) – `home.open().goToHolidays().searchPackages(...)`
- **Explicit waits** instead of a single 50-second implicit wait
- **Data-driven** via TestNG `@DataProvider`
- **Config-driven** browser, waits and result count, overridable from the command line
- **ThreadLocal WebDriver**, ready for parallel runs
