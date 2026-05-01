package day20;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration
		
		ArrayList Mylist = new ArrayList();
		//List Mylist = new ArrayList();
		//ArrayList <String>Mylist = new ArrayList<String>();	

		//Adding data into ArrayList
		//Heterogeneous data 
		
		Mylist.add(100);
		Mylist.add(10.5);
		Mylist.add("Welcome");
		Mylist.add('a');
		Mylist.add(true);
		Mylist.add(null);
		Mylist.add(null);
		Mylist.add(100);
		
		
		//find size of arraylist
		System.out.println("size of arraylist"+ Mylist.size());
		
		//printing data 
		System.out.println("printing data from arraylist"+ Mylist);
		
		//remove 5th element 
		Mylist.remove(6);
		System.out.println("After removing"+Mylist);
		
		//Insert Element in array
		
		Mylist.add(2, "addedNewValue");
		System.out.println("Inserted value :"+ Mylist);
		
		//Access specific element in array
		
		System.out.println(Mylist.get(3));
		
		//using normal for loop
		/*
		for(int i=0; i<Mylist.size(); i++)
		{
			System.out.println(Mylist.get(i));
		}
		*/
		//check arraylist is empty or not
		
		System.out.println("is array list empty: "+ Mylist.isEmpty());
		
		//remove specific index
		
		ArrayList Mylist2 = new ArrayList();
		Mylist2.add("Welcome");
		Mylist2.add(100);
		Mylist2.add(10.5);
		
		Mylist.removeAll(Mylist2);
		System.out.println(Mylist);
	}

}
