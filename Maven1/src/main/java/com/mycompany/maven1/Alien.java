package com.mycompany.maven1;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement

public class Alien {
    private String name;
    private int points;
    
    public Alien(){}
    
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
