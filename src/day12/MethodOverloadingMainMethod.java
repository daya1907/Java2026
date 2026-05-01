package day12;

public class MethodOverloadingMainMethod {

	void main(int x) 
	{
		System.out.println(x);
	}

	void main(String y) 
	{
		System.out.println(y);
	}

	void main(String s1, String s2)
	{
		System.out.println(s1+s2);
	}

	public static void main(String[] args) {
		
		MethodOverloadingMainMethod ov = new MethodOverloadingMainMethod();
				ov.main(12);
				ov.main("Dipak");
				ov.main("hey", " Diapk");

	}

}
