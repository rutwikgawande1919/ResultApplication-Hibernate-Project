package com.Demoo.resultapplicationHibernateProject.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    private int id;
    private String firstname;
    private String lastname;
    private String gender;
    private int mathmarks;
    private int englishmarks;
    private int sciencemarks;
    private double percentage;

    // Method to calculate percentage
    public void calculatePercentage() {
        this.percentage = (mathmarks + englishmarks + sciencemarks)/3.0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getMathmarks() {
        return mathmarks;
    }

    public void setMathmarks(int mathmarks) {
        this.mathmarks = mathmarks;
    }

    public int getEnglishmarks() {
        return englishmarks;
    }

    public void setEnglishmarks(int englishmarks) {
        this.englishmarks = englishmarks;
    }

    public int getSciencemarks() {
        return sciencemarks;
    }

    public void setSciencemarks(int sciencemarks) {
        this.sciencemarks = sciencemarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public String toString() {
    	System.out.println("-----------------------");
        return "id=" + id + "\n"
             + "firstname=" + firstname + "\n"
             + "lastname=" + lastname + "\n"
             + "gender=" + gender + "\n"
             + "mathmarks=" + mathmarks + "\n"
             + "englishmarks=" + englishmarks + "\n"
             + "sciencemarks=" + sciencemarks + "\n"
             + "percentage=" + percentage + "\n";
  
    }
}