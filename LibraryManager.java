/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Library;

import java.util.List;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Ranggah Rajasa Rudiwangsa
 */
public class LibraryManager {

    public int calculateTotalRevenue(List<Book> bookList) {
        return bookList.stream()
                .mapToInt(book -> book.calculateRentalFee())
                .sum();
    }

    public void filterEBooks(List<Book> bookList) {
        bookList.stream()
                .filter(book -> book instanceof DigitalAccess)
                .forEach(book -> book.displayInfo());
    }

    public void exportReceiptToFile(List<Book> bookList, List<String> bookCodes, String fileName) {
        LocalDateTime localTimeData = LocalDateTime.now();
        DateTimeFormatter showTimeFormat = DateTimeFormatter.ofPattern("dd-MM-yy HH-mm-ss");
        String transactionTimeFormatted = localTimeData.format(showTimeFormat);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write("============================================");
            writer.newLine();
            writer.write("       RANGGAH MUSIC STUDIO RECEIPT        ");
            writer.newLine();
            writer.write("============================================");
            writer.newLine();
            writer.write("Transaction Date : " + localTimeData.format(showTimeFormat));
            writer.newLine();
            writer.write("--------------------------------------------");
            writer.newLine();
            int index = 0;
            for (Book book1 : bookList) {
                String logTransaksi = String.format("[%s] %s - Rental Duration: %d day(s) - Fee: IDR %d",
                        bookCodes.get(index),
                        book1.title,
                        book1.rentalDurationDays,
                        book1.rentalPricePerDay * book1.rentalDurationDays);
                writer.write(logTransaksi);
                writer.newLine();
                index++;
            }
            int totalRevenue = calculateTotalRevenue(bookList);
            writer.write("--------------------------------------------");
            writer.newLine();
            writer.write("Total Revenue     : IDR " + totalRevenue);
            writer.newLine();
            writer.write("============================================");
            writer.newLine();
            writer.newLine();
            writer.newLine();

            System.out.println("\n[SYSTEM SUCCESS] Transaction receipt successfully saved to '" + fileName + "'!");

        } catch (IOException e) {
            System.out.println("[FILE ERROR] Failed to write receipt file: " + e.getMessage());
        }
    }
}
