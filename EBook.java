/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Library;

/**
 *
 * @author Ranggah Rajasa Rudiwangsa
 */
public class EBook extends Book implements DigitalAccess {

    private int fileSizeMB;

    public EBook(String title, int rentalPricePerDay, int rentalDurationDays, int fileSizeMB) {
        super(title, rentalPricePerDay, rentalDurationDays);
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public int getCloudServerFee() {
        return 3000;
    }

    @Override
    public int getAccessBandwith() {
        return 1000;
    }

    @Override
    public int calculateRentalFee() {
        return (rentalPricePerDay * rentalDurationDays) + (fileSizeMB * SERVER_DAILY_RATE);
    }

}
