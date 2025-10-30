import java.util.Arrays; 

/**
 * Ment to be fired by the driver program!
 * This is the skelecton / body of the inputs that will eventually be cycled through
 * This will be the final resting area if you will!
 * HAPPY HALLOWEEN!
 *
 * @author Rowan Cutler
 * @version v2.0
 * @Since 10/30/2025
 */
public class ArrayMethods
{
 private int[] myArray = {7,8,8,3,4,9,8,7}; //creates an array MY FIRST ARRAY YAY!
 public int count() { 
/**
 * Java Docs
 * creates a counter variable
 * we use a 'special' for loop if you will, to iterate through the array I put num to prevent an error
 *we add on to the counter as it loops through the array which will leave us with the final amount of values
 */ 
    int counter = 0;           
     for ( int num : myArray) {
           counter ++;
        }
       return counter; 
        
    }
    
 public int sum() {
/**
 * Java Docs
 *Creates a previous variable to store the previous iterated value in myArray
 *Adds the num value which is actually just the Array's current iteration to previous
 */ 
     int previous = 0; 
     for (int num : myArray) {
           
         previous += num; 
     }
     return previous;
 }
 
 public double average() {
     /**
 * Java Docs
 * Casts the sum method to double as its called and divides it with count. (Return values of the method)
 */ 
     return (double) sum() / count();
 }
 
 public int findMax() {
    /**
 * Java Docs
 *assumes the max value is at the iteration of zero
 *cycles through each iteration and compares to see if it greater
 *the greater values will always be replaced into the max varialble
 *
 */
     int max = myArray[0]; 
    for (int num : myArray) {
     if (num > max) {
         
         max = num; 
         
     }
    
    }
    
    return max;
}
    
 public int findIndexOfMax() {
     /**
 * Java Docs
 * once again  finds the max variable but with 'normal' for loop 
 * When a compared max is assigned so is the index of that value 
 * when for loop is complete it would have 'sifted' out all the smaller variable and INDEXES
 * 
 * WAAAAAAAAAALAAAAAAA!
 */  
     int maxIndex = 0;
      int max = myArray[0]; 
    for (int index = 0; index < myArray.length ; index++) {
     if (myArray[index] > max) {
         
         max = myArray[index];
         maxIndex = index;    
       
     }
     
    }
     return maxIndex;
   
    }
 
 public void print(int[] inArray) {
     /**
 * Java Docs
 *prints the array just as a computer would
 */  
     System.out.print("{" );
     for (int i = 0; i> inArray.length; i++) {
      
           System.out.print(inArray[i]+ ", ");
           if (inArray.length > 0) {
               System.out.print(inArray[i]);
               
               
           }
           System.out.print("}");
      
        }
 }
   
}