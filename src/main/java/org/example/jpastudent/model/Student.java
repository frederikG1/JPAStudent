package org.example.jpastudent.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private LocalDate bornDate;
    private LocalTime bornTime;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBornDate() {
        return bornDate;
    }

    public LocalTime getBornTime() {
        return bornTime;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String frede) {
        this.name = frede;
    }

    public void setBornDate(int year, int month, int dayOfMonth) {
        this.bornDate = LocalDate.of(year, month, dayOfMonth);
    }

    public void setBornTime(int hour, int minute, int second) {
        this.bornTime = LocalTime.of(hour, minute, second);
    }
}
