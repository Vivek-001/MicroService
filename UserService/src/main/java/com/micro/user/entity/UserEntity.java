package com.micro.user.entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_service")

public class UserEntity {
    @Id
    @Column(name = "ID")
    private String UserId;
    private String name;
    String email; // no modifier → package-private
    private String about;

    @Transient
    List<Rating> allRating= new ArrayList<>();

    public void setUserId(String userId) {
        UserId = userId;
    }

    public String getUserId() {
        return UserId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAbout() {
        return about;
    }

    public List<Rating> getAllRating() {
        return allRating;
    }

    public void setAllRating(List<Rating> allRating) {
        this.allRating = allRating;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAbout(String about) {
        this.about = about;
    }
}
