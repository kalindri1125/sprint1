package com.Travel_Management_System;

import static com.Travel_Management_System.AllOperations.*;

//Import all operation methods from AllOperations.java
//(Each method will handle CRUD for one entity: Customer, Hotel, etc.)

public class MainOperation 
{
	
	public static void mainOps()
	{
		while(true)
		{
			 // ====== MAIN MENU ======
            System.out.println("\n========= Travel Management System =========");
            System.out.println("Press 1. Customer Operations");
            System.out.println("Press 2. Booking Operations");
            System.out.println("Press 3. Package Operations");
            System.out.println("Press 4. Hotel Operations");
            System.out.println("Press 5. Payment Operations");
            System.out.println("Press 6. Cancellation Operations");
            System.out.println("Press 7. Exit");
            
            int input = sc.nextInt();
            
            switch(input)
            {
            case 1:
                // Call method from AllOperations.java for customer CRUD
                customerOperations();
                System.out.println("=======================================");
                break;

            case 2:
                // Call method for booking CRUD
                bookingOperations();
                System.out.println("=======================================");
                break;
                
            case 3:
                // Call method for travel package CRUD
                packageOperations();
                System.out.println("=======================================");
                break;
                
            case 4:
                // Call method for hotel CRUD
                hotelOperations();
                System.out.println("=======================================");
                break;
                
            case 5:
                // Call method for payment CRUD
                paymentOperations();
                System.out.println("=======================================");
                break;
                
            case 6:
                // Call method for cancellation CRUD
                cancellationOperations();
                System.out.println("=======================================");
                break;
                
            case 7:
                // Exit the system gracefully
                System.out.println("Exiting Travel Management System... Goodbye!");
                System.exit(0);
                break;
                
            default:
                // Handle wrong inputs
                System.out.println("Invalid choice, please try again!");
            }
		}
	}
	
	public static void main(String[] args) 
	{
		mainOps();
	}
}
