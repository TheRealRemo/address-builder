package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder addressBuilder = new StringBuilder();
        System.out.print("Please enter your full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Please enter your billing street: ");
        String billingStreet = scanner.nextLine();
        System.out.print("Please enter your billing city: ");
        String billingCity = scanner.nextLine();
        System.out.print("Please enter your billing zip: ");
        String billingZip = scanner.nextLine();
        System.out.print("Please enter your shipping street: ");
        String shippingStreet = scanner.nextLine();
        System.out.print("Please enter your shipping city: ");
        String shippingCity = scanner.nextLine();
        System.out.print("Please enter your shipping zip: ");
        String shippingZip = scanner.nextLine();


    }
}
