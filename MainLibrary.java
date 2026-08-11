/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.Library;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

/**
 *
 * @author Ranggah Rajasa Rudiwangsa
 */
public class MainLibrary {

    public static int readValidInteger(Scanner input, String prompt) {
        while (true) {
            try {
                System.out.println(prompt);
                int number = input.nextInt();
                input.nextLine();
                return number;
            } catch (Exception e) {
                System.out.println("[ERROR] Input must be a valid integer! Please try again.");
                input.nextLine();
            }
        }
    }

    public static int readValidRentalDuration(Scanner input, String prompt) {
        while (true) {
            try {
                System.out.println(prompt);
                int rentalDurationDays = input.nextInt();
                input.nextLine();
                if (rentalDurationDays < 1) {
                    throw new InvalidLoanDurationException("[BUSINESS ERROR] Rental duration must be atleast 1 day!");
                } else if (rentalDurationDays > 14) {
                    throw new InvalidLoanDurationException("[BUSINESS ERROR] Rental duration can't be more than 14 days!");
                }
                return rentalDurationDays;
            } catch (InvalidLoanDurationException e) {
                System.out.println(e.getMessage());
                System.out.println("-------------------------------");
            } catch (Exception e) {
                System.out.println("[ERROR] Input must be a valid integer! Please try again.");
                System.out.println("-------------------------------");
                input.nextLine();
            }
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== LIBRARY BOOK LOAN ===");
        System.out.println("-------------------------------");
        LibraryManager manager = new LibraryManager();
        Scanner input = new Scanner(System.in);
        List<Book> loanRack = new ArrayList<>();
        Map<String, Book> libraryCatalog = new HashMap<>();
        List<String> bookCodes = new ArrayList<>();
        int bookIndex = 1;
        boolean error = true;
        while (error) {
            System.out.println("Select book type: ");
            System.out.println("A. Physical Book");
            System.out.println("B. EBook");
            String choice = input.nextLine();
            if (!choice.equalsIgnoreCase("a") && !choice.equalsIgnoreCase("b")) {
                System.out.println("[ERROR] Input must be a valid choice! Please try again.");
                System.out.println("-------------------------------");
                error = true;
                continue;
            } else {
                error = false;
            }
            System.out.println("Input book title: ");
            String bookTitle = input.nextLine();
            int rentalPricePerDay = readValidInteger(input, "Enter rental fee: ");
            int rentalDurationDays = readValidRentalDuration(input, "Enter rental duration (days): ");
            String bookCode = String.format("BK-%02d", bookIndex);
            bookCodes.add(bookCode);
            if (choice.equalsIgnoreCase("a")) {
                int coverDamageDeposit = readValidInteger(input, "Enter cover damage deposit fee: ");
                loanRack.add(new PhysicalBook(bookTitle, rentalPricePerDay, rentalDurationDays, coverDamageDeposit));
            } else if (choice.equalsIgnoreCase("b")) {
                int fileSizeMB = readValidInteger(input, "Enter file size (MB): ");
                loanRack.add(new EBook(bookTitle, rentalPricePerDay, rentalDurationDays, fileSizeMB));
            }
            libraryCatalog.put(bookCode, loanRack.get(bookIndex - 1));
            bookIndex++;
            System.out.println("Do you want to add more books? (A = Yes / Press Any Key = No)");
            String addMore = input.nextLine();
            if (addMore.equalsIgnoreCase("a")) {
                error = true;
            }
        }
        for (Book book : loanRack) {
            book.displayInfo();
            System.out.println("-------------------------------");
        }

        int totalRevenue = manager.calculateTotalRevenue(loanRack);
        System.out.println("Total library revenue: IDR " + totalRevenue + ".");
        System.out.println("-------------------------------");
        System.out.println("=== CATALOG SEARCH FEATURE ===");
        System.out.println("Enter book code to search: ");
        String searchCode = input.nextLine();
        Book searchResult = libraryCatalog.get(searchCode);
        if (searchResult != null) {
            System.out.println("Book found!");
            searchResult.displayInfo();
        } else {
            System.out.println("Book not found.");
        }
        manager.exportReceiptToFile(loanRack, bookCodes, "library_receipt.txt");
    }
}
