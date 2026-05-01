package day1;

public class PracticeOnly {

	public static void main(String[] args) {

		// 1. write a java program to reverse String- "Good Morning "
		/*
		 * String input = "Good Morning"; String reversed = "";
		 * 
		 * for (int i = input.length() - 1; i >= 0; i--) { reversed = reversed +
		 * input.charAt(i); } System.out.println("Orignal String :" + input);
		 * System.out.println("Reversed String :" + reversed);
		 */

		// 2. Write a java program to reverse the given array. arr = {12, 34, 45,
		// 56,90,99);

		// 2. Write a java program to reverse the given array. arr = {12, 34,
		// 45,56,90,99)

		/*
		 * int arry[] = { 12, 34, 45, 56, 90, 99 };
		 * 
		 * int start = 0; int end = arry.length - 1;
		 * 
		 * while (start < end) { int temp = arry[start]; arry[start] = arry[end];
		 * arry[end] = temp;
		 * 
		 * start++; end--; } System.out.println("Reverse arrays :" +
		 * Arrays.toString(arry)); // [99, 90, 56, 45, 34, 12]
		 */

		// find a number is even or odd
		/*
		 * int num = 35; if (num % 2 == 0) { System.out.println("Number is Even :" +
		 * num);
		 * 
		 * } else { System.out.println("Number is odd"); }
		 */

		// find lenght of string

		/*
		 * //using length method String st = "ShreeKrushna";
		 * 
		 * int length = st.length(); System.out.println(length);
		 */

		/*
		 * //without using length method
		 * 
		 * String st="Good Morning"; int count =0;
		 * 
		 * for(char c : st.toCharArray()) { count++; } System.out.println(count);
		 */

		// write a java program to reverse integer number

		/*
		 * Scanner sc= new Scanner(System.in); System.out.println("Enter a value: ");
		 * int num = sc.nextInt();
		 * 
		 * 
		 * 
		 * int rev=0;
		 * 
		 * while(num!=0) { rev = rev*10 + num%10; num = num/10; }
		 * System.out.println("Reverse no :"+ rev);
		 * 
		 * 
		 * //using string buffer /* StringBuilder sb = new StringBuilder();
		 * 
		 * sb.append(num); StringBuilder rev = sb.reverse();
		 * System.out.println("reverse no: "+ rev);
		 */

		// Palindrome Number in Java --121
		/*
		 * Scanner sc = new Scanner(System.in); System.out.println("Enter your number");
		 * int num = sc.nextInt();
		 * 
		 * int orignalnum = num; int reversenum = 0;
		 * 
		 * int rev = 0;
		 * 
		 * while (num != 0) { int digit = num % 10; // extract last digit rev = rev * 10
		 * + digit; // build reversed number num = num / 10; // remove last digit }
		 * 
		 * if (orignalnum == rev) { System.out.println(orignalnum +
		 * " is a Palindrome Number"); } else { System.out.println(orignalnum +
		 * " is NOT a Palindrome Number"); }
		 * 
		 * 
		 * //reverse string good morning
		 * 
		 * String orignalstr = "Good Morning"; String reverse = "";
		 * 
		 * for (int i = orignalstr.length() - 1; i >= 0; i--) { reverse = reverse +
		 * reverse.charAt(i); } System.out.println("orignal String: " + orignalstr); //
		 * System.out.println("Reverse String:" + reverse);
		 */

		//find lenght of string
		
		String st = "This is the lenth";
		System.out.println(st.length());
	}

}