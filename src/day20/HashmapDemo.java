package day20;

import java.util.HashMap;

public class HashmapDemo {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		//Adding pairs
		hm.put(121, "Ram");
		hm.put(122, "sham");
		hm.put(123, "krushna");
		hm.put(124, "karn");
		hm.put(121, "Ram");
		
		System.out.println(hm);    //{121=Ram, 122=sham, 123=krushna, 124=karn}
		
		//remove pair
		
		hm.remove(122);
		System.out.println("After removing "+ hm);    //After removing {121=Ram, 123=krushna, 124=karn}
		
		//reading data from hashmap
		System.out.println(hm.keySet());  //[121, 123, 124]
		System.out.println(hm.values());  //[Ram, krushna, karn]
		

	}

}
