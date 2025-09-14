package com.micro.hotel.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "hotel_service")
public class Hotel {
    @Id
    private String id;
    private String name;
    private String location;
    private String about;

    public String getLocation() {
        return location;
    }

    public String getAbout() {
        return about;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

}
