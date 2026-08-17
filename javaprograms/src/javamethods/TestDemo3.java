//Default Constructor
package javamethods;

public class TestDemo3 {
	int age;
	String name;
	long number;
	String city;
	
	public static void main(String[] args) {
		TestDemo3 t=new TestDemo3 ();
		t.show();
		System.out.println("main method started");
		System.out.println("age is:" +t.age);
		System.out.println("name is:" +t.name);
		System.out.println("phone number is:" +t.number);
		System.out.println("city is:" +t.city);
		
		
		

	}
	void show() {
		System.out.println("age is:" +age);
		System.out.println("name is:" +name);
		System.out.println("phone number is:" +number);
		System.out.println("city is:" +city);
		
	
	
	}
	

}
