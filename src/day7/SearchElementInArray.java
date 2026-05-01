package day7;

public class SearchElementInArray {

	public static void main(String[] args) {
		
		int a[]= {1,2,3,4,5};
		int search_array = 9;
		
		boolean status = false;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i]== search_array)
			{
				
				System.out.println("Element Found");
				status=true;
				break;
			}
			
		}
		if(status==false)
		{
			System.out.println("Element not found");
		}

	}

}
