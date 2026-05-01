package day9;

public class ReverseString {

	public static void main(String[] args) {
		/*
		// Reverse a String = "Welcome"

		String s = "Selenium";
		String rev = "";
		
		for(int i=s.length()-1; i>=0; i--)
		{
			rev=rev + s.charAt(i);
			
		}
			System.out.println("Reverse a String : "+ rev);
		*/
			//Approch 2
			
		String r = "WelCome";
		String revs = "";
		
		char a[]=r.toCharArray();
		
		for(int i=a.length-1; i>=0; i--)
		{
			revs=revs + a[i];
		}
		
			System.out.println("Reverse A String: "+ revs);
			
			
			//String Buffer
			
			StringBuffer s = new StringBuffer("Dayanand");
			System.out.println(s.reverse());
	}
}
