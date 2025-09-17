
package com.mycompany.lab1_251;

import java.util.Scanner;

public class Lab1_251 {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Enter a number (rock:0, paper:1, scissor:2) : ");
        int userChoice = input.nextInt();
        int computerChoice = (int) (Math.random() * 3);
        
        
        // if stetment 
        if (userChoice < 0 || userChoice > 2) {
            System.out.println("Invalid input. Please enter 0, 1, or 2.");
        } 
        else {
            

            System.out.print("The computer's choice was ");
            switch (computerChoice) {
                case 0:
                    System.out.print("rock. ");
                    break;
                case 1:
                    System.out.print("paper. ");
                    break;
                case 2:
                    System.out.print("scissor. ");
                    break;
            }
            // nother if
            if (userChoice == computerChoice) {
                System.out.println("It's a draw.");
            } 
            else if ((userChoice == 0 && computerChoice == 2) ||(userChoice == 1 && computerChoice == 0) ||(userChoice == 2 && computerChoice == 1)) {
                System.out.println("You win!");
            } 
            else {
                System.out.println("You lose.");
            }
        }
    }
}
