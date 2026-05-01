package day20;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		
		HashSet myset = new HashSet();
		
		myset.add(100);
		myset.add(10.5);
		myset.add("WelCome");
		myset.add('A');
		myset.add(100);
		myset.add(null);
		myset.add(false);
		myset.add(null);
		
		//printing hashset
		System.out.println(myset);    //[null, A, 100, 10.5, false, WelCome]
		
		//remove element 
		myset.remove("WelCome");
		System.out.println("After removing :" + myset);
		
		//Inserting Element -- Not Possible
		
		//Access Specific Element -- Not Possible
		
		
		//read all the element using for loop
		/*
		for(Object x : myset)
		{
			System.out.println(x);
		}
		*/
		
		 
	}

}
