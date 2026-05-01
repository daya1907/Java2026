package day7;

import java.util.Arrays;

public class SortingElementsArray {

	public static void main(String[] args) {
		
		int a[]= {100,200,300,700,600,500};
		
		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));

	}

}
