/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;
public class activity_game {
 
    static String [] messages = {
        "Too Low! Try again.",
        "Too High! Try again.",
        "Correct! You Won!"
    };
    
        public static void checkGuess(int guess, int number) {
        
            if (guess < number) {
            System.out.println(messages[0]);
            
          } else if (guess > number) {
            System.out.println(messages[1]);
            
          } else {
          
            System.out.println(messages[2]);
          } }
            
       public static void main(String[] args) {
       
            Scanner input = new Scanner (System.in);
       
                int number = 15;
                int guess = 0; 
       
       System.out.println("=============");
                System.out.println("Guess the Number Game");
       
       System.out.println("=============");
                System.out.println("Guess the secret number (1-20)!");
                
                while (guess != number) {
                    System.out.print("Enter your guess (0 to exit): ");
                        guess = input.nextInt();
                        
                        if (guess == 0) {
                        
                        
                        
        System.out.println("Thanks for Playing!");
            System.exit(0);
                        }
                        
                        for (int i = 0; i < 1; i++) {
                        
             checkGuess (guess, number);     
                        }
                
         }
                
                System.out.println("Congratulations! You guessed the number!");
                    System.out.println("Thanks for playing!");
                    
                    input.close();
       
       
       }
              
    }
    


