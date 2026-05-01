package day1;

import java.util.Arrays;

public class Practice2 {

	public static void main(String[] args) {

		// 2. Write a java program to reverse the given array. arr = {12, 34,
		// 45,56,90,99)
		/*
		 * 
		 * int arry[] = { 12, 34, 45, 56, 90, 99 };
		 * 
		 * int start = 0; int end = arry.length - 1;
		 * 
		 * while (start < end) { int temp = arry[start]; arry[start] = arry[end];
		 * arry[end] = temp;
		 * 
		 * start++; end--; } System.out.println("Reverse arrays :" +
		 * Arrays.toString(arry)); //[99, 90, 56, 45, 34, 12]
		 */

		// write a java progream to find no is even or odd

		int num = 234;
		if (num % 2 == 0) {
			System.out.println("Number is even: " + num);
		} else {
			System.out.println("Number is odd : " + num);
		}
	}

}
