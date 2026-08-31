/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author Masilela Sayneth
 * @studentnumber 23012463
 */

import java.util.Scanner;

public class MasilelaSayneth_Main {

   static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
      System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION ");
      
        System.out.println("***************************************");
        
        
       
        
        while (true){
            
            System.out.println("Enter (1) to launch menu or any other key to exit: ");
      
        String launch = scanner.nextLine();
        
        if(!launch.equals("1")){
            
           System.out.println("Exiting application ...");
           break;
        }
        
            MasilelaSayneth_Products.DisplayMenu();
        
        System.out.println("Please enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice){
        
            case 1 -> MasilelaSayneth_Products.CaptureProduct();
            
            case 2 -> MasilelaSayneth_Products.SearchProduct();
            case 3 -> MasilelaSayneth_Products.UpdateProduct();
            case 4 -> MasilelaSayneth_Products.DeleteProduct();
            
            case 5 -> MasilelaSayneth_Products.PrintReport();
            
            case 6 -> MasilelaSayneth_Products.ExitApplication();
            
            default -> System.out.println(" Invalid choice ");
        }
        }   
        }
    }

    

    
