/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vending;

/**
 *
 * @author admin
 */
import java.util.Scanner;
public class Vending {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String[] snacks = {"Chpis", "Chocolate", "Cookies", "Nuts", "Candy", "Crackers" };
        double[] snacks_Price = {15.0, 20.0, 10.0, 18.0, 12.0, 14.0};
        
        String[] drinks = {"Coke", "Iced tea", "Water", "Orange Juice", "Coffee", "Milk" };
        double[] drinks_Price = {25.0, 20.0, 15.0, 30.0, 25.0, 20.0};
        
        char again;
        
        do {            
            System.out.println("\n====== Vending Machine ======");
            System.out.println("1. Snacks");
            System.out.println("2. Drinks");
            System.out.println("Choose category: ");
            int category = sc.nextInt();
            //Eto yung snacks mo
            if (category == 1){
                System.out.println("\n------ Snacks Menu -----");
                //eto naman yung menu ng snacks lahat ng snacks mo lalabas ng name
                for(int i = 0; i < snacks.length; i++){
                    System.out.println((i + 1 ) + ". " + snacks[i] + " - PHP " + snacks_Price[i]);              
                }
                //eto naman yung mamimili kana ng snacks mo 
                System.out.println("Select snack (1-" + snacks.length + "): ");
                int choice = sc.nextInt();
                if (choice >= 1 && choice <= snacks.length){
                    System.out.println("---------------");
                    //eto naman yung resibo para yung choice - 1 ayan yung explain neto is diba yung index mag sisimula sa 0 then gagawin niyang 1 yung nag sisimulang 0
                    //kaya kahit na i 1 mo siya okay lang pag nag 0 siya d
                System.out.println("You selected: " + snacks[choice - 1 ] + " - PHP " + snacks_Price[choice - 1] );               
                }
                else {
                    System.out.println("Invalid Snacks Selection ");
                }          
            }
            else if (category == 2 ){
                System.out.println("\n----- Drinks Menu -----");
                    for(int i = 0; i < drinks.length; i++ ){
                    System.out.println((i + 1 ) + ". " + drinks[i] + " - PHP " + drinks_Price[i]);
            }
                    System.out.println("Select drink (1-" + drinks.length + "): ");
                    //pag tinanong ka kung bakit nag double yung choice mo dahil mag kaiba silang if 
                    int choice = sc.nextInt(); 
                    //eto naman tawag dito nested if
                    if(choice >= 1 && choice <= drinks.length ){
                        System.out.println("You Selected: " + drinks[choice - 1] + " - PHP " + drinks_Price[choice - 1]);    
                    }
            }
            else {
                System.out.println("Invalid category: ");
            }
            
            System.out.println("\nDo you want to buy again (Y/N): ");
            again = sc.next().charAt(0);
                {
                    
                }
        } while (again == 'Y' || again == 'y');
            System.out.println("Thank you for using the vending machine!");
        
    }
}
