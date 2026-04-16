/*
Name: Namith Gangireddyvari  Period: 4

Assignment: Savings Calculator Lab Pt.2

Calculates and displays the amount of money that a person saves when putting their savings in a bank savings account or 
investing in the money in the stock market over a specified period of years. 
The program also sees the money saved between bank savings accounts and invensting money in the stock market.

What I learned:

a. Methods are used to organize code into peices that perform a task

b. Methods can return values if specified. The return value needs to be assigned to a variable with the appropriate type

c. To return a value to the hundreths place, I can multiply the value by 100 and then divide by 100.0
*/

import java.util.Scanner;

public class PD4NamithGCalculateSavingsPart1{
   public static void main (String [] args) {
   
      Scanner moneyInput = new Scanner(System.in);
      Scanner timeInput = new Scanner(System.in);
      
      //Gets initial money invested from the user as an input
      System.out.print("Enter the amount of money saved: ");
      double money = moneyInput.nextDouble();
      //Gets the lenght of the investment from the user as an input
      System.out.print("Enter the number of years the money will be invested: ");
      double time = timeInput.nextDouble();
      
      //Money saved with the stock market
      double stockSavings = stockMarketSavings(money, time);
      //Money saved with the savings account
      double bankSavings = bankAccountSavings(money, time);
      double differance = bankSavings - stockSavings;
      //Takes the differance and formats it 8 decimal places
      differance = Math.round(differance*Math.pow(10, 8))/Math.pow(10, 8);
      //Prints the differance of money saved between the stock market and a savings account
      System.out.println("You can expect to save $" + differance + " more by investing in the stock market.");
   }//main
   
   //Determins how much money the user will save if the savings went towards the stock market
   static double stockMarketSavings(double principal, double time){
      double account = principal*Math.pow(1.0025,4*time);
      //Sets the value to the nearest hundreth
      double accountPrint = Math.round(account*100.0)/100.0;
      System.out.println("In a savings account with 1% annual interest for "+ (int)time +" years, you will save: $"
                         + accountPrint);
      return account;
   }//stockMarketSavings
      
   //Determins how much money the user will save if the savings went towards a savings account
   static double bankAccountSavings(double principal, double time){
      double account = principal*Math.pow(Math.E,0.07*time);
      //Sets the value to the nearest hundreth
      double accountPrint = Math.round(account*100.0)/100.0;
      System.out.println("If you invest this money in the stock market for "+ (int)time +
      " years, you can expect to save: $" + accountPrint);
      return account;
   }//bankAccountSavings
      
}//PD4NamithGCalculateSavingsPart1

/*
Outputs:

Enter the amount of money saved: 10000
Enter the number of years the money will be invested: 10
In a savings account with 1% annual interest for 10 years, you will save: $11050.33
If you invest this money in the stock market for 10 years, you can expect to save: $20137.53
You can expect to save $9087.19697341 more by investing in the stock market.

Enter the amount of money saved: 15
Enter the number of years the money will be invested: 20
In a savings account with 1% annual interest for 20 years, you will save: $18.32
If you invest this money in the stock market for 20 years, you can expect to save: $60.83
You can expect to save $42.5115302 more by investing in the stock market.

*/