
package day11;

public class GrieetingsMain {

    public static void main(String[] args) {
        Greetings gr = new Greetings();
        gr.m1();  // should print "Hello"
        
        
        String s=gr.m2();
        System.out.println(s);
        
        gr.m3("john");
        		
    }
    
}