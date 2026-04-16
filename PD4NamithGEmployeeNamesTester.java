/*****************************************************************************************************************
NAME: Namith Gangireddyvari     
PERIOD: 4
DUE DATE: 1/30/22

PURPOSE: You are a programmer for a company of 7 employees. 
The owner of the company only hires people whose first name begins with the 
last character of their last name and their middle name begins with the next-to-last 
character in their last name (i.e. h. t. Smith or z. e. Lopez).

WHAT I LEARNED: How to pass arrays through methods
         
CREDITS (BE SPECIFIC: FRIENDS, PEERS, ONLINE WEBSITE): 

****************************************************************************************************************/

import java.util.Scanner;

public class PD4NamithGEmployeeNamesTester   // rename this to follow the file naming convention
{
   public static void main (String [] args)
   {
      String[] empLast = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Joe", "Stern"};
      String[] empFullName = new String[empLast.length]; 

      EmployeeNames fullList = new EmployeeNames();
      empFullName = fullList.convertName(empLast);

      for(int i = 0; i<empFullName.length; i++){
        System.out.println(empFullName[i]);
      }
   }


} 

class EmployeeNames{
  public static String[] convertName (String[] names){
    String[] newArray = new String[names.length];
    for(int i = 0; i < names.length; i++){
      String first = names[i];
      String middle = names[i];
      first = first.substring(first.length()-1);
      middle = middle.substring(middle.length()-2,middle.length()-1);
      newArray[i] = first + ". " + middle + ". " + names[i];
    }
    return newArray;
  }
} //EmployeeNames

/*
Output:

h. t. Smith
n. o. Johnson
s. m. Williams
n. w. Brown
s. e. Jones
e. o. Joe
n. r. Stern

*/