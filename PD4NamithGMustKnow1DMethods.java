public class PD4NamithGMustKnow1DMethods
{
   public static void main (String [] args)
   {
      // when you test your program, modify a accordingly or create
      // other integer arrays for testing purposes
      int [] a = {1,2,3,4,5};
      print (a); 
      System.out.println("\nIs []a in increaseing order:"+inIncreasingOrder (a));
      int [] b = {2,5,1,7,2};
      System.out.println("Is []b in increaseing order:"+inIncreasingOrder (b));
      System.out.println("Is []b in decreaseing order:"+inDecreasingOrder (b));
      int [] c = {5,4,3,2,1};
      System.out.println("Is []c in increaseing order:"+inIncreasingOrder (c));
      System.out.println("Is []c in decreaseing order:"+inDecreasingOrder (c));
   
   } // main
   
   // precondition: a.length >= 1 and a is an integer array
   // postcondition: return true if elements in a are in ascending order; otherwise, returns false
   public static boolean inIncreasingOrder (int [] a)
   {
      for(int i = 0; i < a.length-1; i++){
         if(a[i] > a[i+1]){
           return false;
         }
      }
      return true;
   }  // inIncreasingOrder
   
   
   // precondition: a.length >= 1 and a is an integer array
   // postcondition: return true if elements in a are in descending order; otherwise, returns false
   public static boolean inDecreasingOrder (int [] a)
   {
      for(int i = 0; i < a.length-1; i++){
         if(a[i] < a[i+1]){
           return false;
         }
      }
      return true;
   } // inDecreasingOrder
   
   // precondition: a has been properly initialized and is an integer array
   // postcondition: print out the elements of a and insert a space between adjacent elements
   public static void print (int [] a)
   {
      for(int i = 0; i < a.length; i++){
         System.out.print(a[i]+" ");
      }
   } // print
} // MustKnow1DMethods




