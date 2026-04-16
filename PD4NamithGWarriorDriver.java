/*
Name: Namith Gangireddyvari  Period: 4

Assignment: Nerd Wars

Purpose of the lab is to fight warriors
to see who would win in a fight

What I learned:
   a. How to use the equals() method to compare attributes of classes
   source: https://www.geeksforgeeks.org/overriding-equals-method-in-java/
*/



import java.util.Scanner;

public class PD4NamithGWarriorDriver{

   public static void main (String [] args) {
   
      //Creates 2 warriors
      Warrior p1 = new Warrior("Player 1", 'F');
      Warrior p2 = new Warrior("Player 2", 'F');
   
      //Prints warrior's stats
      System.out.print(p1);
      System.out.print(p2);
      
      //fights warriors
      p1.fight(p2);
   }// main 
   
}// display Character
 
class Warrior{

   private String userName;
   private int IQ;
   private int strength;
   private char socialClique;

   //No need for default constructor as you will always need a name and clique predetermined
   /*Precondition: name is a string and social is a character*/
   /*Postcondition: none*/
   public Warrior(String name, char social){
      userName = name;
      IQ = 0;
      strength = 0;
      socialClique = social;
      this.generateStats();
   }// warrior (method)
   
   //Checks to see if the 2 objects have the same values for attributes
   /*Precondition: name is a string and social is a character*/
   /*Postcondition: must return false if condion is not met*/
   public boolean equals(Warrior p2){
      if(this == p2){
         return true;
      }else{
         return false;
      }
   
   }// equals
   
   /*Precondition: none*/
   /*Postcondition: none*/
   public String toString(){
      return "Name: " + userName + "   " + 
             "Clique: " + socialClique + "   " + 
             "IQ: " + IQ + "   " + 
             "Strength: " + strength + "\n";
   }// toString
   
   //Creates random stats for player based on class
   /*Precondition: socialClique is one of the valid options*/
   /*Postcondition: none*/
   public void generateStats(){
      if (socialClique == 'N'){
         IQ = (int)(Math.random()*61+120);
         strength = (int)(Math.random()*61+20);
      }else if(socialClique == 'J'){
         IQ = (int)(Math.random()*61+80);
         strength = (int)(Math.random()*51+50);
      }else if(socialClique == 'P'){
         IQ = (int)(Math.random()*61+90);
         strength = (int)(Math.random()*51+40);
      }else if(socialClique == 'T'){
         IQ = (int)(Math.random()*31+60);
         strength = (int)(Math.random()*21+80);
      }else if(socialClique == 'F'){
         IQ = (int)(Math.random()*121+60);
         strength = (int)(Math.random()*100+1);
      }
   }// generateStats
   
   /*Precondition: there are 2 objects to be compared*/
   /*Postcondition: none*/
   public void fight(Warrior p2){
      //If warriors have the same atributes
      if (this.equals(p2)){
         System.out.println("Draw");
      }else{
         //When Player 1 has higher IQ by 20
         if(this.getIQ() - p2.getIQ() >= 20){
            System.out.println(this.getName()+" wins by IQ");
         //When Player 2 has higher IQ by 20
         }else if(p2.getIQ() - this.getIQ() >=20){
            System.out.println(p2.getName()+" wins by IQ");
         //When Player 1 has higher strength and IQ differance is less than 20   
         }else if(this.getStrength() > p2.getStrength()){
            System.out.println(this.getName()+" wins by strength");
         //When Player 2 has higher strength and IQ differance is less than 20
         }else if(p2.getStrength() > this.getStrength()){
            System.out.println(p2.getName()+" wins by strength");
         //When Player 2 has higher IQ and same strength
         }else if(p2.getIQ() > this.getIQ()){
            System.out.println(p2.getName()+" wins by IQ");
         //When Player 1 has higher IQ and same strength
         }else if(this.getIQ() > p2.getIQ()){
            System.out.println(this.getName()+" wins by IQ");
         //All same stats
         }else{
            System.out.println(this.getName()+" & "+p2.getName()+" drawed");
         }
      }  
   }// fight
   
   public int getStrength(){
      return strength;
   }// getStrength
   
   public int getIQ(){
      return IQ;
   }// getIQ
   
   public String getName(){
      return userName;
   }//getName
}// Warrior


/*
Outputs:

   Name: Player 1   Clique: F   IQ: 124   Strength: 74
   Name: Player 2   Clique: F   IQ: 168   Strength: 18
   Player 2 wins by IQ
   
   Name: Player 1   Clique: F   IQ: 107   Strength: 90
   Name: Player 1   Clique: F   IQ: 123   Strength: 63
   Player 1 wins by strength
   
   Name: Player 1   Clique: F   IQ: 180   Strength: 82
   Name: Player 2   Clique: F   IQ: 126   Strength: 86
   Player 1 wins by IQ
   
   Name: Player 1   Clique: F   IQ: 147   Strength: 55
   Name: Player 2   Clique: F   IQ: 166   Strength: 86
   Player 2 wins by strength
*/