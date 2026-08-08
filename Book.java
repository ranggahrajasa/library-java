/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Library;

/**
 *
 * @author Ranggah Rajasa Rudiwangsa
 */
public abstract class Book {

    protected String title;
    protected int rentalPricePerDay;
    protected int rentalDurationDays;

    public Book(String title, int rentalPricePerDay, int rentalDurationDays) {
        this.title = title;
        this.rentalPricePerDay = rentalPricePerDay;
        this.rentalDurationDays = rentalDurationDays;
    }
    public void displayInfo(){
        System.out.println("[INFO] Book Title: " + title + " | Rental Price: Rp" + rentalPricePerDay + "/day.");
    }
    
    public abstract int calculateRentalFee();
}
