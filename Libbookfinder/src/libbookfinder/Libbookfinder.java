/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package libbookfinder;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Libbookfinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     
        System.out.print("Enter number of book codes in the inventory: ");
        int n = sc.nextInt();

        int[] bookCodes = new int[n];

      
        System.out.println("Enter " + n + " book codes:");
        for (int i = 0; i < n; i++) {
            bookCodes[i] = sc.nextInt();
        }

     
        System.out.print("Enter book code to search: ");
        int target = sc.nextInt();

      
        int count = 0;
        for (int i = 0; i < bookCodes.length; i++) {
            if (bookCodes[i] == target) {
                count++;
            }
        }

    
        if (count > 0) {
            System.out.println("Book exists in inventory.");
            System.out.println("Number of copies: " + count);
        } else {
            System.out.println("Book not found in inventory.");
        }

        sc.close();
    }
}