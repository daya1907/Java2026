package day11;

public class CunstructorDemo {

	
	int x , y;   				//default constructor 
	CunstructorDemo()
	{
		x=100;
		y=200;
	}
	
	
	CunstructorDemo(int a, int b)    //parameterized constructor
	{
		x=a;
		y=b;
		
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
	public static void main(String[] args) {
		
		CunstructorDemo cd = new CunstructorDemo(10,20);   //invoke default constructor
		cd.sum();
		
		
	}

}
