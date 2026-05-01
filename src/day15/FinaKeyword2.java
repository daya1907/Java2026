package day15;

class Test1 {
	final int a = 10;
}

class test2 extends Test1

{
	int b = 20;
}
public class FinaKeyword2 {

	public static void main(String[] args) {
		
		Test1 st = new Test1();
		test2 stt = new test2();
		
		System.out.println(st.a);
		System.out.println(stt.b);

	}
}
