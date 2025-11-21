package h2;

public class H2_main {
   public static void main(String [] args) {
	   int n = 222222;
	   int digits = 3;
	   int[] a = {0,0,0,0,0,0,0,0,0};
	   
	   if (n < 10) {
		   digits = 1;
	   }
	   
	   if (10 <= n && n <= 99) {
		   digits = 2;
	   }
	   
	   if (100 <= n && n <= 999) {
		   digits = 3;
	   }
	   
	   if (1000 <= n && n <= 9999) {
		   digits = 4;
	   }
	   
	   if (10000 <= n && n <= 99999) {
		   digits = 5;
	   }
	   
	   if (100000 <= n && n <= 999999) {
		   digits = 6;
	   }
	   
	   if (1000000 <= n && n <= 9999999) {
		   digits = 7;
	   }
	   
	   if (10000000 <= n && n <= 99999999) {
		   digits = 8;
	   }
	   
	   if (100000000 <= n && n <= 999999999) {
		   digits = 9;
	   }
	   
	   int temp = n;
       int index = 8;

       while (temp > 0) {
           a[index] = temp % 10;
           temp = temp / 10;
           index--;
       }

       System.out.println(n);
       System.out.println(digits);

       for (int i = 0; i < a.length; i++) {
           System.out.print(a[i] + " ");
       }
   }
}
