/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Library;

/**
 *
 * @author Ranggah Rajasa Rudiwangsa
 */
public class PhysicalBook extends Book {

    private int coverDamageDeposit;

    public PhysicalBook(String title, int rentalPricePerDay, int rentalDurationDays, int coverDamageDeposit) {
        super(title, rentalPricePerDay, rentalDurationDays);
        this.coverDamageDeposit = coverDamageDeposit;
    }

    @Override
    public int calculateRentalFee() {
        return (rentalPricePerDay * rentalDurationDays) + coverDamageDeposit;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Additional Info -> This type of book is the best for your eyes health!");
    }
}
