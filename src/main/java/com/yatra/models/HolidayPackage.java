package com.yatra.models;

/**
 * Plain data object for one holiday package from the results page.
 */
public class HolidayPackage {

    private final int rank;
    private final String name;
    private final String itinerary;
    private final String price;

    public HolidayPackage(int rank, String name, String itinerary, String price) {
        this.rank = rank;
        this.name = name;
        this.itinerary = itinerary;
        this.price = price;
    }

    public int getRank() {
        return rank;
    }

    public String getName() {
        return name;
    }

    public String getItinerary() {
        return itinerary;
    }

    /** Price as shown on the site, e.g. "24,999". */
    public String getPrice() {
        return price;
    }

    /** Price as a number, e.g. 24999. Returns 0 if it cannot be read. */
    public long getPriceValue() {
        String digits = price.replaceAll("[^0-9]", "");
        return digits.isEmpty() ? 0 : Long.parseLong(digits);
    }

    @Override
    public String toString() {
        return rank + ". " + name
                + System.lineSeparator() + "   Itinerary : " + itinerary
                + System.lineSeparator() + "   Price     : Rs." + price;
    }
}
