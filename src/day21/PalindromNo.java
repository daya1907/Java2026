package day21;

public class PalindromNo {

	public static void main(String[] args) {
		
		//check String is plandrom or not
		
		String name = "madaam";
		String rev = "";
		
		for(int i = name.length()-1; i>=0; i--)
			
			rev = rev + name.charAt(i);
		

	if(name.equals(rev))

	{
		
		System.out.println("String is palnidrom");
	}
	
	else System.out.println("String is Not palnidrom");

	}
}

