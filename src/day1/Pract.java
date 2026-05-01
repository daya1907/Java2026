package day1;

public class Pract {

	public static void main(String[] args) {

		// reverse string good morning

		String orignalstr = "Good Morning";
		String reverse = " ";

		for (int i = orignalstr.length() - 1; i >= 0; i--) {
			reverse = reverse + orignalstr.charAt(i);
		}
		System.out.println("orignal String: " + orignalstr);
		System.out.println("Reverse String:" + reverse);

	}

}

/*
 * String input = "Good Morning"; String reversed = "";
 * 
 * for (int i = input.length() - 1; i >= 0; i--) { reversed = reversed
 * +input.charAt(i); } System.out.println("Orignal String :" + input);
 * System.out.println("Reversed String :" + reversed);
 */