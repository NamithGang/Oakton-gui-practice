  /*****************************************************************************************************************
NAME:      
PERIOD:
DUE DATE: 

PURPOSE:    

WHAT I LEARNED:    
         
CREDITS (BE SPECIFIC: FRIENDS, PEERS, ONLINE WEBSITE): 

****************************************************************************************************************/

public class NamithG_PD4_OneDimLab
{
   public static void main(String[] args)
   {
      int [] array = {15, -5, 25, 75, 9, -2, -80, -100, 99, 21, 23, 40, 45, 67,
                       100, 44, 28, 1, 3};
                                  
      System.out.println ("Max: " + findMax(array));
      System.out.println ("Min: " + findMin(array));
      System.out.println ("MaxIndex: " + findMaxIndex(array));
      System.out.println ("MinIndex: " + findMinIndex(array));
      System.out.println ("Search result: " + find (array, 3));
   
      System.out.print ("Positive array: " );
      printArray (posArray(array));
      System.out.print ("Negative array: " );
      printArray (negArray(array));
   				   
      System.out.print ("Even members array: " );
      printArray (evenMembers(array));  
      System.out.print ("Odd members array: " );
      printArray (oddMembers(array)); 			
          
      System.out.println("Sum : " + sum(array));
      System.out.println("Avg : " + average(array));
   
   }  // main

   // postcondition: find and return the max element in a
   public static  int findMax(int [] a)
   {
      int maxNum = a[0];
      for (int i = 1; i < a.length; i++){
         if (a[i] > maxNum){
            maxNum = a[i];
         }
      }   
      return maxNum;
   }
   // postcondition: find and return the index of the max element in a
   public static int findMaxIndex(int [] a)
   {
      int maxNum = a[0];
      int maxIndex = 0;
      for (int i = 1; i < a.length; i++){
         if (a[i] > maxNum){
            maxNum = a[i];
            maxIndex = i;
         }
      }   
      return maxIndex;
   }

   // postcondition: find and return the min element in a
   public static int findMin(int [] a)
   {
      int minNum = a[0];
      for (int i = 1; i < a.length; i++){
         if (a[i] < minNum){
            minNum = a[i];
         }
      }   
      return minNum;
   }
   // postcondition: find and return the index of the min element in a
   public static int findMinIndex(int [] a)
   {
      int minNum = a[0];
      int minIndex = 0;
      for (int i = 1; i < a.length; i++){
         if (a[i] < minNum){
            minNum = a[i];
            minIndex = i;
         }
      }   
      return minNum;
   }

   // postcondition: check to see if target can be found in a or not.  If yes, return
   //                true; otherwise, returns false.
   public static boolean find (int [] a, int target)
   {
      for (int i = 0; i < a.length; i++){
         if (a[i] == target){
            return true;
         }
      }   
      return false;	
   } 
   
   // postcondition: put all the negative numbers in an array and return it
   // Hint: 
   // Step 1: Use a for loop to find out how many negative numbers are in parameter a
   // Step 2: Use that number to create an int array of that size
   // Step 3: Use a for loop to traverse a and whenever a negative number is found,
   //             store that number in the newly created negative array.
   public static int [] negArray (int [] a)
   {
      int numOfNeg = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i] < 0){
            numOfNeg++;
         }
      }
      int[] nArray = new int[numOfNeg];
      int index = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i] < 0){
            nArray[index] = a[i];
            index++;
         }
      }
      return nArray;      // null is a reference used in Java
   }

   // postcondition: put all the positive numbers in a in an array and return the array
   public static int [] posArray(int [] a)
   {
      int numOfPos = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i] > 0){
            numOfPos++;
         }
      }
      int[] pArray = new int[numOfPos];
      int index = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i] > 0){
            pArray[index] = a[i];
            index++;
         }
      }
      return pArray; 
   }
	
   // postcondition: sum up all the numbers in a and return the sum
   public static int sum (int [] a)
   {
      int sumNum = 0;
      for (int i = 0; i < a.length; i++){
            sumNum += a[i];
      }   
      return sumNum;
   }
   // postcondition: find the average of all the numbers in a 
   public static double average(int [] a)
   {
      double avgNum = 0;
      for (int i = 0; i < a.length; i++){
            avgNum += a[i];
      }
      avgNum /= a.length;   
      return avgNum;
   }
	
   // postcondition: put all the even numbers in a in an array and return the array
   public static int [] evenMembers(int [] a)
   {
      int numOfEven = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i]%2 == 0){
            numOfEven++;
         }
      }
      int[] eArray = new int[numOfEven];
      int index = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i]%2 == 0){
            eArray[index] = a[i];
            index++;
         }
      }
      return eArray; 
   	
   }
	
   // postcondition: put all the odd numbers in a in an array and return the array	 
   public static  int [] oddMembers(int [] a)
   {
      int numOfOdd = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i]%2 == 1){
            numOfOdd++;
         }
      }
      int[] oArray = new int[numOfOdd];
      int index = 0;
      for(int i = 0; i < a.length; i++){
         if(a[i]%2 == 1){
            oArray[index] = a[i];
            index++;
         }
      }
      return oArray;
   }
	
   // postcondition: print all the elements in a onto the screen
   // Suggestion: practice using for-each loop
   public static void printArray (int [] a)
   {
      for (int i = 0; i < a.length; i++)
         System.out.print (a[i] + " ");  // don't use println
      System.out.println();
   }

}

