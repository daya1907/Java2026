package day6;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		/*
		//Declare value
		int a[]=new int[5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		*/

		//Approach 2
		int a[]= {100,200,300,400,500}; 
		
		//find length of an array
		/*
		System.out.println(a.length);
		
		
		//read single value form an array
		
		System.out.println(a[3]);
		
		
	//read all values form an arrays
		
		for(int i=0;i<a.length; i++)
		{
			System.out.println(a[i]);
		}
		*/
		
		//inhansed for loo[
		
		for(int x:a)
		{
			System.out.println(x);
		}
	}

}
