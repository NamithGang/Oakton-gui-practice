/****************************************************************************
 Name: Namith Gangireddyvari
 Lab: 2D array Lab
 Date submitted: 3/6/22

 Purpose of the program: To reserve seats for a show
 What I Learned (be as specific as possible):
 How to set values for a 2d array with arrays of values not assigned to a predetermined array
 
 The credits: who and/or what website(s) helped you (must state 
 what information you got from your helper or website)

 Students (names) you helped (to what extent): 
 Krishay Shah (PD 4), helped me with how to set values in the constructor method when 2d
 array was declared with no values outside the method
 ****************************************************************************/

import java.util.Scanner;
public class PD4NamithGTheaterSeatingChart{
  public static void main(String[] args) {
    final int YES = 0;   
    final int BY_PRICE = 2;
    final int BY_SEAT = 1;
    // purchase a ticket
    // define some constants here based on what we use in the code below
    TheaterSeatingChart chart = new TheaterSeatingChart();
    boolean notDonePurchasing = true;
    Scanner console = new Scanner (System.in);

    //Continues until user stops
    while (notDonePurchasing){
      chart.printSeatingChart();
      System.out.print ("\nDo you want to purchase a ticket? \nEnter 0 for Yes, 1 for No : ");
      int choice = console.nextInt();

      if (choice == YES){
        System.out.print("\n** LET US START **");
        System.out.print("\nWould you like to choose a seat by number or by price? " + 
                          "\nEnter 1 for \"Choose by number\", 2 for \"Choose by price\": ");
        int seatChoice = console.nextInt();
        //If user picks 1
        if (seatChoice == BY_PRICE){
          // your code goes here
          chart.pickPrice();
        }
        //If user picks 2
        else if (seatChoice == BY_SEAT){
          // your code goes here
          chart.pickSeat(0);
        }
         
        } // outer if
        else{
          System.out.println ("\nGoodbye!");
          notDonePurchasing = false;
         }
         
    } // while
    console.close();
  } // main
} // TheaterSeatDriver


class TheaterSeatingChart{
  Scanner select = new Scanner(System.in);
  //Seats avaiable with price
  private int[][] seats;
  // precondition:
  // postcondition:
  public TheaterSeatingChart(){
    seats = new int [][]{
      {30, 40, 50, 50, 50, 50, 50, 50, 40, 30},
      {20, 30, 40, 40, 50, 50, 40, 40, 30, 20},
      {20, 20, 30, 30, 40, 40, 30, 30, 20, 20},
      {10, 10, 20, 20, 20, 20, 20, 20, 10, 10},
      {10, 10, 20, 20, 20, 20, 20, 20, 10, 10},
      {10, 10, 20, 20, 20, 20, 20, 20, 10, 10},
      {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
      {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
      {10, 10, 10, 10, 10, 10, 10, 10, 10, 10}
    };
  }
    
  // precondition: User types 0 to continue program
  // postcondition: displays current seating chart with legend
  public void printSeatingChart(){
    System.out.println("**************************************");
    System.out.println("Seat#: 1  2  3  4  5  6  7  8  9  10");

    //Prints all seats with price/availability
    for(int i = seats.length-1; i>=0; i--){
      System.out.print("Row "+(i+1)+": ");
      for(int k = 0; k < seats[i].length; k++){
        System.out.print(seats[i][k]+" ");
      }
      System.out.println();
    }
  System.out.println("\nLEGEND:\n"+ 
                     "number represents ticket price\n"+
                     "-1 indicates the seat has been sold");
  System.out.println("**************************************");
  }  // printSeatingChart
   

    
  // precondition: user types 2 for how to pick seat
  // postcondition: Prompts user to pick wanted price and calls the pickSeat method
  public void pickPrice(){
    //number of seats with wanted price
    int optionCheck = 0;
    //goes until user has options to pick seats of wanted price
    while(optionCheck == 0){
      //Valid prices will be 10, 20, 30 , 40, and 50
      System.out.print("\nEnter your price range: ");
      int price = select.nextInt();
      //Checks every seat if same price as user wanted
      for(int i = 0; i < seats.length; i++){
        for(int k = 0; k < seats[i].length; k++){
          if(seats[i][k] == price){
            //Writes header when there is options for user.
            //Writes only 1 time
            if(optionCheck == 0){
              System.out.println("\nThe following seats are available for $" + price);
            }
            System.out.println("Row "+ (i+1) +", Seat " + (k+1));
            optionCheck++;
          }
        }
      }
      //If there was no choices for the user, prompted again
      if(optionCheck == 0){
        System.out.println("\nI知 sorry. The theater does not offer any seats for $"
                         +price+". Please choose a ticket price from $10-$50.");
      }else{
        //Uses price picked from this method
        pickSeat(price);
      }
    }
  } // pickPrice
   
   
  // precondition: If user picks 1 for how to choose seat or if called by pickPrice
  // postcondition: Prompts user to pick seat desired 
  public void pickSeat(int price){
    boolean isValid = false;
    //Runs until a correct seat can be booked
    while(!isValid){
      System.out.print("\nPlease input your preferred row. ");
      int row = select.nextInt();
      System.out.print("\nPlease input your preferred seat. ");
      int col = select.nextInt();
      //Prevents index out of bounds error
      if(row <= 0 || col <= 0 || row > 9 || col > 10){
        System.out.println("\nYou chose a wrong seat!");
        continue;
      }
      //If user picks a seat that has already been booked
      if(seats[row-1][col-1] == -1){
        System.out.println("\nI知 sorry, that seat has already been purchased.");
      //If price is same as user seat choice, or if user   
      //directly picked a seat without price specified
      //condition is 0 because pickPrice prevents price from being 0
      //so if price is 0, that means the user wants to pick seat based on location
      }else if(price == seats[row-1][col-1] || price == 0){
        isValid = true;
        System.out.println("\nYou have purchased seat "+col+
                           " in Row "+row+" for $" +seats[row-1][col-1]+".");
        seats[row-1][col-1] = -1;
        System.out.println("\nThank you!");
      }else{
        System.out.println("\nYou chose a wrong seat!");
      }
    }
  } // pickSeat 
   
  // you might need to write some private methods for this class for
  // internal use only 

} // TheaterSeatingChart


/*
OUTPUT
**************************************
Seat#: 1  2  3  4  5  6  7  8  9  10
Row 9: -1 10 10 10 10 10 10 10 10 10 
Row 8: 10 10 10 10 10 10 10 10 10 10 
Row 7: 10 10 10 10 10 10 10 10 10 10 
Row 6: 10 10 20 20 20 20 20 20 10 10 
Row 5: 10 10 20 20 20 20 20 20 10 10 
Row 4: 10 10 20 20 20 20 20 20 10 10 
Row 3: 20 20 30 30 40 40 30 30 20 20 
Row 2: 20 30 40 40 50 50 40 40 30 20 
Row 1: -1 40 50 50 50 50 50 50 -1 -1 

LEGEND:
number represents ticket price
-1 indicates the seat has been sold
**************************************

Do you want to purchase a ticket? 
Enter 0 for Yes, 1 for No : 0

** LET US START **
Would you like to choose a seat by number or by price? 
Enter 1 for "Choose by number", 2 for "Choose by price": 1

Please input your preferred row. 9

Please input your preferred seat. 10

You have purchased seat 10 in Row 9 for $10.

Thank you!
**************************************
Seat#: 1  2  3  4  5  6  7  8  9  10
Row 9: -1 10 10 10 10 10 10 10 10 -1 
Row 8: 10 10 10 10 10 10 10 10 10 10 
Row 7: 10 10 10 10 10 10 10 10 10 10 
Row 6: 10 10 20 20 20 20 20 20 10 10 
Row 5: 10 10 20 20 20 20 20 20 10 10 
Row 4: 10 10 20 20 20 20 20 20 10 10 
Row 3: 20 20 30 30 40 40 30 30 20 20 
Row 2: 20 30 40 40 50 50 40 40 30 20 
Row 1: -1 40 50 50 50 50 50 50 -1 -1 

LEGEND:
number represents ticket price
-1 indicates the seat has been sold
**************************************

Do you want to purchase a ticket? 
Enter 0 for Yes, 1 for No : 0

** LET US START **
Would you like to choose a seat by number or by price? 
Enter 1 for "Choose by number", 2 for "Choose by price": 1

Please input your preferred row. 9

Please input your preferred seat. 1

I知 sorry, that seat has already been purchased.

Please input your preferred row. 9

Please input your preferred seat. 11

You chose a wrong seat!

Please input your preferred row. 4

Please input your preferred seat. 0

You chose a wrong seat!

Please input your preferred row. 4

Please input your preferred seat. 8

You have purchased seat 8 in Row 4 for $20.

Thank you!
**************************************
Seat#: 1  2  3  4  5  6  7  8  9  10
Row 9: -1 10 10 10 10 10 10 10 10 -1 
Row 8: 10 10 10 10 10 10 10 10 10 10 
Row 7: 10 10 10 10 10 10 10 10 10 10 
Row 6: 10 10 20 20 20 20 20 20 10 10 
Row 5: 10 10 20 20 20 20 20 20 10 10 
Row 4: 10 10 20 20 20 20 20 -1 10 10 
Row 3: 20 20 30 30 40 40 30 30 20 20 
Row 2: 20 30 40 40 50 50 40 40 30 20 
Row 1: -1 40 50 50 50 50 50 50 -1 -1 

LEGEND:
number represents ticket price
-1 indicates the seat has been sold
**************************************

Do you want to purchase a ticket? 
Enter 0 for Yes, 1 for No : 0

** LET US START **
Would you like to choose a seat by number or by price? 
Enter 1 for "Choose by number", 2 for "Choose by price": 2

Enter your price range: 0

I知 sorry. The theater does not offer any seats for $0. Please choose a ticket price from $10-$50.

Enter your price range: 10

The following seats are available for $10
Row 4, Seat 1
Row 4, Seat 2
Row 4, Seat 9
Row 4, Seat 10
Row 5, Seat 1
Row 5, Seat 2
Row 5, Seat 9
Row 5, Seat 10
Row 6, Seat 1
Row 6, Seat 2
Row 6, Seat 9
Row 6, Seat 10
Row 7, Seat 1
Row 7, Seat 2
Row 7, Seat 3
Row 7, Seat 4
Row 7, Seat 5
Row 7, Seat 6
Row 7, Seat 7
Row 7, Seat 8
Row 7, Seat 9
Row 7, Seat 10
Row 8, Seat 1
Row 8, Seat 2
Row 8, Seat 3
Row 8, Seat 4
Row 8, Seat 5
Row 8, Seat 6
Row 8, Seat 7
Row 8, Seat 8
Row 8, Seat 9
Row 8, Seat 10
Row 9, Seat 2
Row 9, Seat 3
Row 9, Seat 4
Row 9, Seat 5
Row 9, Seat 6
Row 9, Seat 7
Row 9, Seat 8
Row 9, Seat 9

Please input your preferred row. 7

Please input your preferred seat. 10

You have purchased seat 10 in Row 7 for $10.

Thank you!
**************************************
Seat#: 1  2  3  4  5  6  7  8  9  10
Row 9: -1 10 10 10 10 10 10 10 10 -1 
Row 8: 10 10 10 10 10 10 10 10 10 10 
Row 7: 10 10 10 10 10 10 10 10 10 -1 
Row 6: 10 10 20 20 20 20 20 20 10 10 
Row 5: 10 10 20 20 20 20 20 20 10 10 
Row 4: 10 10 20 20 20 20 20 -1 10 10 
Row 3: 20 20 30 30 40 40 30 30 20 20 
Row 2: 20 30 40 40 50 50 40 40 30 20 
Row 1: -1 40 50 50 50 50 50 50 -1 -1 

LEGEND:
number represents ticket price
-1 indicates the seat has been sold
**************************************

Do you want to purchase a ticket? 
Enter 0 for Yes, 1 for No : 0

** LET US START **
Would you like to choose a seat by number or by price? 
Enter 1 for "Choose by number", 2 for "Choose by price": 2

Enter your price range: 0

I知 sorry. The theater does not offer any seats for $0. Please choose a ticket price from $10-$50.

Enter your price range: 10

The following seats are available for $10
Row 4, Seat 1
Row 4, Seat 2
Row 4, Seat 9
Row 4, Seat 10
Row 5, Seat 1
Row 5, Seat 2
Row 5, Seat 9
Row 5, Seat 10
Row 6, Seat 1
Row 6, Seat 2
Row 6, Seat 9
Row 6, Seat 10
Row 7, Seat 1
Row 7, Seat 2
Row 7, Seat 3
Row 7, Seat 4
Row 7, Seat 5
Row 7, Seat 6
Row 7, Seat 7
Row 7, Seat 8
Row 7, Seat 9
Row 8, Seat 1
Row 8, Seat 2
Row 8, Seat 3
Row 8, Seat 4
Row 8, Seat 5
Row 8, Seat 6
Row 8, Seat 7
Row 8, Seat 8
Row 8, Seat 9
Row 8, Seat 10
Row 9, Seat 2
Row 9, Seat 3
Row 9, Seat 4
Row 9, Seat 5
Row 9, Seat 6
Row 9, Seat 7
Row 9, Seat 8
Row 9, Seat 9

Please input your preferred row. 8

Please input your preferred seat. 10

You have purchased seat 10 in Row 8 for $10.

Thank you!
**************************************
Seat#: 1  2  3  4  5  6  7  8  9  10
Row 9: -1 10 10 10 10 10 10 10 10 -1 
Row 8: 10 10 10 10 10 10 10 10 10 -1 
Row 7: 10 10 10 10 10 10 10 10 10 -1 
Row 6: 10 10 20 20 20 20 20 20 10 10 
Row 5: 10 10 20 20 20 20 20 20 10 10 
Row 4: 10 10 20 20 20 20 20 -1 10 10 
Row 3: 20 20 30 30 40 40 30 30 20 20 
Row 2: 20 30 40 40 50 50 40 40 30 20 
Row 1: -1 40 50 50 50 50 50 50 -1 -1 

LEGEND:
number represents ticket price
-1 indicates the seat has been sold
**************************************

Do you want to purchase a ticket? 
Enter 0 for Yes, 1 for No : 0

** LET US START **
Would you like to choose a seat by number or by price? 
Enter 1 for "Choose by number", 2 for "Choose by price": 1

Please input your preferred row. 5

Please input your preferred seat. 1

You have purchased seat 1 in Row 5 for $10.

Thank you!
**************************************
Seat#: 1  2  3  4  5  6  7  8  9  10
Row 9: -1 10 10 10 10 10 10 10 10 -1 
Row 8: 10 10 10 10 10 10 10 10 10 -1 
Row 7: 10 10 10 10 10 10 10 10 10 -1 
Row 6: 10 10 20 20 20 20 20 20 10 10 
Row 5: -1 10 20 20 20 20 20 20 10 10 
Row 4: 10 10 20 20 20 20 20 -1 10 10 
Row 3: 20 20 30 30 40 40 30 30 20 20 
Row 2: 20 30 40 40 50 50 40 40 30 20 
Row 1: -1 40 50 50 50 50 50 50 -1 -1 

LEGEND:
number represents ticket price
-1 indicates the seat has been sold
**************************************

Do you want to purchase a ticket? 
Enter 0 for Yes, 1 for No : 1

Goodbye!
*/