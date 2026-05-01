package day5;

public class ContinueStatment2 {

	public static void main(String[] args) {
		
		for(int i=1; i<=10; i++)
		{
			if(i==6 || i==7 || i==9)
			{
				continue;
			}
			System.out.println(i);
		}

	}

}
