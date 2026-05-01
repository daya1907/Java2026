package day3;

public class IncrementalOpertor {

	public static void main(String[] args) {
		
		int a = 10;
		a++;
		System.out.println(a); //11
		
		//post increment 
		int b = 20;
		int res=b++;
		System.out.println(res);   //20
		System.out.println(b);    //21
		
		//pre increment
		int c =30;
		int reslt=++c;
		System.out.println(reslt);   //31
		

	}

}
