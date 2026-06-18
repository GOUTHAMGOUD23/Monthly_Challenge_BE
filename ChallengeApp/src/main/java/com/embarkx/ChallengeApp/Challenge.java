package com.embarkx.ChallengeApp;

import jakarta.persistence.*;

import java.util.List;
@Entity
public class Challenge {
    @Id

    private long id;
    @Column( name = "ChallengeMonth")
    private String month;
    private String description;

    public Challenge() {

    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
