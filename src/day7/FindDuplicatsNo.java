package day7;

public class FindDuplicatsNo {

	public static void main(String[] args) {
		
		int a[]= {1,2,3,4,1,1,2,1,};
		int num=1;
		int count=0;
		
		for(int value:a)
		{
			if(value==num)
			{
				count++;
			}
		}
		System.out.println(count);
				
		

	}

}
