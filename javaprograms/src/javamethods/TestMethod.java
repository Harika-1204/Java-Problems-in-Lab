//without return type and without arguments

package javamethods;

public class TestMethod {
	static void hello() {
		System.out.println("Hello method called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		TestMethod t= new TestMethod();
		t.show();
		TestMethod.hello();
		
	}
	void show() {
		System.out.println("main method ended");
		
	}

}
