package h1;

public class H1_main {
   public static void main (String [] args) {
       int[] myArray = {1,2,3,4,5,6,7};

       int n = myArray.length;

       for (int i = 0; i < n / 2; i++) {
           int temp = myArray[i];
           myArray[i] = myArray[n - 1 - i];
           myArray[n - 1 - i] = temp;
       }

       for (int i = 0; i < myArray.length; i++) {
           System.out.print(myArray[i] + " ");
       }
   }
}
