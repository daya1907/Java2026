package day12;

public class AddMain {

	public static void main(String[] args) {
		
		Adder addobj = new Adder();
		addobj.sum();
		addobj.sum(200,200);
		addobj.sum(12, 12);

		addobj.sum(12, 12, 24.4);	//invalid if u difined data type is double so u have to give value like double only
		addobj.sum(12, 12.10);
	}

}
