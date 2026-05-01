package day5;


public class ReverceNumber {
    public static void main(String[] args) {
    	
    	/*
        int num = 1234;   // input number
        int rev = 0;      // to store reversed number

        while (num > 0) {
            int digit = num % 10;       // get last digit
            rev = rev * 10 + digit;     // add digit to reversed number
            num = num / 10;             // remove last digit
        }

        System.out.println("Reversed: " + rev); // Output: 4321
       
         */

		String i = "1234";
		String rev = "";

		for (int num = i.length() - 1; num >= 0; num--) {
			rev = rev + i.charAt(num);
		}
		System.out.println("REverse" + rev);

	}

}
