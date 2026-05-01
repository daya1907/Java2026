package day8;

public class StringMethods {

	public static void main(String[] args) {
		
		String s="Welcome to java class";
		int len = s.length();
		System.out.println(len);
		
		
		//Concat()- join multiple Strings
		
		String s1 = "Welcome ";
		String s2 = "to india";
		String s3=" Automation";
		
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2));
		System.out.println(s1+s2+s3);
		s1.concat(s2).concat(s3);
		
		//using trim method for removing spaces before and after
		
		String m= "   WelCome   ";
		
		System.out.println(m);
		System.out.println("Before Trimung: "+ m.length());
		System.out.println(m.trim());
		System.out.println("After Trimung: "+m.trim().length());
		
		
		//contains methos-  is using is alwaly retun a true or false....
		
		System.out.println(m.contains("wel"));  //false because W is captipl latter but is small thats why
		System.out.println(m.contains("Come"));  // True...
		
		//uquels() and equealignoreCase() methods
		
		String m1="WelCome";
		String m2="WelCome";
		System.out.println(m1==m2);
		System.out.println(m1.equals(m2));
		System.out.println(m1.equals("welCome"));           //False
		System.out.println(m1.equalsIgnoreCase("welCome")); //True
		
		//replace() method replace single.multiple of charater in a string
		
		String st= "This is The That is The and Thats The ";
		System.out.println(st.replace('T', 'S'));             //Shis is She Shat is She and Shats She
		System.out.println(st.replace("The", "Saya"));
				
		//SubString ()- Extract from the main String
		//Starting index=0
		//Ending index=1
		//          0123456789
		String sl= "Automation";     
		System.out.println(sl.substring(1,5));    //utom
		System.out.println(sl.substring(0,10));
		
		//toUpperCase() toLowerCase
		
		String up="Welcome";
		System.out.println(up.toUpperCase());  //WELCOME
		System.out.println(up.toLowerCase());  //welcome
		
		
		//split()  split the string into multiple parts based on delimiter
		
		String g= "dayacgaikwad@gmail.com";
		
		String a[]=g.split("@");
		System.out.println(a[0]); //dayacgaikwad
		System.out.println(a[1]); //gmail.com
		
		
	}
	

}
