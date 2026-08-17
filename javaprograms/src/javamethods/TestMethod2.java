package javamethods;

public class TestMethod2 {
	static void addition(int x,int y,int z,float m,float n) {
		System.out.println("addition is:");
		System.out.println(x+y+z+m+n);
		}
	static void subtraction(int a,int b,float s,int c,int d) {
		System.out.println("subtraction is:");
		System.out.println(a-b-s-c-d);
	}
	static void multiplication(int x, int y,float s,int c,int d) {
		System.out.println("multiplication is:");
		System.out.println(x*y);
	
	}
	static void division(double a,float b,int s,int c,int d) {
		System.out.println("division is:");
		System.out.println(a/b);
		
	}
	static void modulus(double x,int y,int s,float c,int d) {
		System.out.println("modulus is:");
		System.out.println(x%y);
	}

	public static void main(String[] args) {
		addition(10,5,8,6,5);
		subtraction(200,25,32.6f,34,4);
		multiplication(6,88,45.6f,7,56);
		division(24.2,44.2f,5,6,7);
		modulus(24.2,4,6,45.6f,5);
		
		
		
		
	}

}

