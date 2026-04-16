/*
Name: Namith Gangireddyvari  Period: 4

Assignment: Slope Lab

Calculates the equation of a line that passes throguh 2 points that the user has specified.
The program displays the equation in slope-intersept form.
Additionaly, if the program alerts the user if the line is vertical, horizantal, or if the two points
are the same.

What I learned:

a. You can use .nextInt to assign the closest integer from the user input to a variable

source: I used geeksforgeeks to help me learn this consept
*/


import java.util.Scanner;

public class PD4NamithSlope{
   public static void main (String [] args) {
      //Repeats the program for an infinte loop 
      for (;;){ 
         //Prompts the user to input an integer coordinate for the first point 
         System.out.print("Enter the coordinates of point 1 with a space between x y: "); 
         Scanner point1 = new Scanner(System.in);
         //Takes the 1st and 2nd integer found in the input
         //and assigned it to the coordinates respectivly 
         int x1 = point1.nextInt(); 
         int y1 = point1.nextInt(); 
         //Prompts the user to input an integer coordinate for the second point  
         System.out.print("Enter the coordinates of point 2 with a space between x y: "); 
         //Takes the 1st and 2nd integer found in the input 
         //and assigned it to the coordinates respectivly 
         Scanner point2 = new Scanner(System.in); 
         int x2 = point2.nextInt(); 
         int y2 = point2.nextInt();
         
         //Calculates the diffence for the x and y values to deterimine slope 
         double differanceX = x2 - x1; 
         double differanceY = y2 - y1; 
         double slope = differanceY/differanceX; 
         //Determines b/y intersept of y = mx+b 
         //by subtracting the first given y value
         // from the slope mulitplied by the x value
         double yIntersept = y1 - slope*x1;
         
         //Prints equation of line based on the 2 user inputed coordinates
         //Prints error if any of the x or y values of the 2 coordinates are the same
         if (x1 == x2 && y1 == y2){ 
            System.out.println("These points are the same! Invalid output."); 
            System.out.println("Equation of the line: " +
                               "there is not a unique line through these points"); 
         } else if (y1 == y2){ System.out.println("Alert! This line is horizantal."); 
            System.out.println("Equation of the line: y = " + (double)y1);
         } else if (x1 == x2){ 
            System.out.println("Alert! This line is vertical."); 
            System.out.println("Equation of the line: x = " + (double)x1);   
         } else{ 
            //Adds the "+" to the output when the y intersept is more than 0 
            if (yIntersept > 0) 
               System.out.println("Equation of the line: y = " + slope + "x + "
                                   + yIntersept); 
            //Adds the "-" to the output when the y interstept is less than 0. 
            //Uses Math.abs becuase output already has the negative sign 
            else if (yIntersept < 0) 
               System.out.println("Equation of the line: y = " + slope + "x - " 
                                  + Math.abs(yIntersept)); 
            //Does not use yIntersept when the y intersept is 0 
            else
               System.out.println("Equation of the line: y = " + slope + "x"); 
         } 
         
         //Creates a space divider for when the program loops 
         System.out.print("\n");  
      }
   }
}
/*
 Enter the coordinates of point 1 with a space between x y: 6 -8
 Enter the coordinates of point 2 with a space between x y: 6 12
 Alert! This line is vertical.
 Equation of the line: x = 6.0
 
 Enter the coordinates of point 1 with a space between x y: -3 7
 Enter the coordinates of point 2 with a space between x y: 5 7
 Alert! This line is horizantal.
 Equation of the line: y = 7.0
 
 Enter the coordinates of point 1 with a space between x y: -1 -2
 Enter the coordinates of point 2 with a space between x y: 1 1
 Equation of the line: y = 1.5x - 0.5
 
 Enter the coordinates of point 1 with a space between x y: 1 3
 Enter the coordinates of point 2 with a space between x y: 2 5
 Equation of the line: y = 2.0x + 1.0
 
 Enter the coordinates of point 1 with a space between x y: 1 3
 Enter the coordinates of point 2 with a space between x y: 2 6
 Equation of the line: y = 3.0x
 
 Enter the coordinates of point 1 with a space between x y: 2 3
 Enter the coordinates of point 2 with a space between x y: 2 3
 These points are the same! Invalid output.
 Equation of the line: there is not a unique line through these points

*/