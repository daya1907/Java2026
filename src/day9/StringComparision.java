package day9;

public class StringComparision {

	public static void main(String[] args) {
		
		//case1
		String s1="Welcome";
		String s2="Welcome";
		
		System.out.println(s1==s2);         //true
		System.out.println(s1.equals(s2));	//true
		
		//case2
		String s3=new String("Selenium");
		String s4=new String("Selenium");
		System.out.println(s3);
		System.out.println(s4);
		
		System.out.println(s3==s4);         //false  because == is compare object so this is false
		System.out.println(s3.equals(s4));  // true  because equeals() compare value of object so this is true
		
		//case3
		String s5="Abc";
		String s6=new String ("Abc");
		System.out.println(s5==s6);   			 //false
		System.out.println(s5.equals(s6));       //true

	}

}
