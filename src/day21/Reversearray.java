package day21;

public class Reversearray {

	public static void main(String[] args) {
		
		//reverse an array = "Automation Testing"
		
		//-----------------------------------------------------//
		
		String orignalstr = "Automation";
		String reverse = "";
		
		for(int i = orignalstr.length()-1; i>=0; i--)
		{
			reverse = reverse + orignalstr.charAt(i);
		}
		
		System.out.println("Orignal String :" + orignalstr);
		System.out.println("reverse String :" + reverse);
	}

}
