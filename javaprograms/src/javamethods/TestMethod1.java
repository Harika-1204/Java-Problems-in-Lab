//without return type + with arguments

package javamethods;

public class TestMethod1 {
	static void addition(int x,int y) {
		System.out.println("addition is:");
		System.out.println(x+y);
		}
	static void subtraction(int a,int b) {
		System.out.println("subtraction is:");
		System.out.println(a-b);
	}
	static void multiplication(int x, int y) {
		System.out.println("multiplication is:");
		System.out.println(x*y);
	
	}
	static void division(double a,float b) {
		System.out.println("division is:");
		System.out.println(a/b);
		
	}
	static void modulus(double x,int y) {
		System.out.println("modulus is:");
		System.out.println(x%y);
	}

	public static void main(String[] args) {
		addition(10,5);
		subtraction(200,2);
		multiplication(6,8);
		division(24.2,44.2f);
		modulus(24.2,4);
		
		
		
		
	}

}
