package com.mycompany.maven2;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement

public class Alien {
    
    private int Id;
    private String name;
    private int points;
    
    public Alien(){}
    
    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }
    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

