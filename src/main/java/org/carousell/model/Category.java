package org.carousell.model;

import java.util.List;

public class Category {

    private String name;

    public Category(String name, List<Listing> listings) {
        this.name = name;
        this.listings = listings;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Listing> getListings() {
        return listings;
    }

    public void setListings(List<Listing> listings) {
        this.listings = listings;
    }

    private List<Listing> listings;

}
