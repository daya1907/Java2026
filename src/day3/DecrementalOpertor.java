package day3;

public class DecrementalOpertor {
	
	public static void main(String[] args) {
		
		int a = 20;
		a--;
		System.out.println(a);		//20
		
		//post decremental
		
		int b = 10;
		
		int result = b--;
		System.out.println(result);   //10
		System.out.println(b);   //9
		
		// pre
		int c = 100;
		int res =--c;
		System.out.println(res); //99
		System.out.println(c);   //99
		
		
		
		
	}

}
