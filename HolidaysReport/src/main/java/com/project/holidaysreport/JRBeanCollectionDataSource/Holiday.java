package com.project.holidaysreport.JRBeanCollectionDataSource;

import java.io.Serializable;

//POJO
public class Holiday implements Serializable {
    private String country;
    private String name;
    private String date;
    public Holiday() {}
    public Holiday(String country, String name, String date) {
        this.country = country;
        this.name = name;
        this.date = date;
    }
    public String getCountry() {
        return country;
    }
    public String getName() {
        return name;
    }
    public String getDate() {
        return date;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDate(String date) {
        this.date = date;
    }
}
