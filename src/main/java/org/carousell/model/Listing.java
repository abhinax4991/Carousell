package org.carousell.model;

import java.util.Date;

public class Listing {
    private String title;
    private String description;
    private float price;
    private User user;

    public Listing(String title, String description, float price, User user, Date createdAt) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.user = user;
        this.createdAt = createdAt;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    Date createdAt;

}
