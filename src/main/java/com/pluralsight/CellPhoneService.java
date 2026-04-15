package com.pluralsight;

import java.util.Scanner;

public class CellPhoneService {
    public static void main(String[] args) {
        // Create a new instance of CellPhone
        CellPhone cellPhone1 = new CellPhone();

        // Create a new instance of CellPhone
        CellPhone cellPhone2 = new CellPhone();

        // Create a scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for cell phone information and set the properties
        System.out.println("Enter info for phone 1:");
        System.out.print("What is the serial number? ");
        int serialNumber = scanner.nextInt();  // Read integer value
        cellPhone1.setSerialNumber(serialNumber);
        scanner.nextLine();  // Consume newline

        System.out.print("What model is the phone? ");
        String model = scanner.nextLine();  // Read entire line till newline
        cellPhone1.setModel(model);

        System.out.print("Who is the carrier? ");
        String carrier = scanner.nextLine();
        cellPhone1.setCarrier(carrier);

        System.out.print("What is the phone number? ");
        String phoneNumber = scanner.nextLine();
        cellPhone1.setPhoneNumber(phoneNumber);

        System.out.print("Who is the owner of the phone? ");
        String owner = scanner.nextLine();
        cellPhone1.setOwner(owner);


        //Second Phone
        // Prompt user for cell phone information and set the properties
        System.out.println("\nEnter info for phone 2:");
        System.out.print("What is the serial number? ");
        cellPhone2.setSerialNumber(scanner.nextInt());
        scanner.nextLine();  // Consume newline

        System.out.print("What model is the phone? ");
        cellPhone2.setModel(scanner.nextLine());

        System.out.print("Who is the carrier? ");
        cellPhone2.setCarrier(scanner.nextLine());

        System.out.print("What is the phone number? ");
        cellPhone2.setPhoneNumber(scanner.nextLine());

        System.out.print("Who is the owner of the phone? ");
        cellPhone2.setOwner(scanner.nextLine());



        //Display
        display(cellPhone1);
        display(cellPhone2);

        //Space
        System.out.println("\n");

        //Call dial
        cellPhone1.dial("855-555-2222");

        //Space
        System.out.println("\n");

        //Phone 1 dial phone 2
        cellPhone1.dial(cellPhone2.getPhoneNumber());

        //Space
        System.out.println("\n");

        //Phone 2 dial Phone 1
        cellPhone2.dial(cellPhone1.getPhoneNumber());

        // Close the scanner
        scanner.close();

        /*//Second Cellphone instance
        CellPhone cellPhone2 = new CellPhone();
         */

       /* // Display the properties of the phone using getters
        System.out.println("\nCellPhone Details:");
        System.out.println("Serial Number: " + cellPhone1.getSerialNumber());
        System.out.println("Model: " + cellPhone1.getModel());
        System.out.println("Carrier: " + cellPhone1.getCarrier());
        System.out.println("Phone Number: " + cellPhone1.getPhoneNumber());
        System.out.println("Owner: " + cellPhone1.getOwner());
        */

        /*//Call dial
        cellPhone1.dial("855-555-2222");
         */



    }
    public static void display(CellPhone cellPhone1){

        // Display the properties of the phone using getters
        System.out.println("\nCellPhone Details:");
        System.out.println("Serial Number: " + cellPhone1.getSerialNumber());
        System.out.println("Model: " + cellPhone1.getModel());
        System.out.println("Carrier: " + cellPhone1.getCarrier());
        System.out.println("Phone Number: " + cellPhone1.getPhoneNumber());
        System.out.println("Owner: " + cellPhone1.getOwner());

    }




}