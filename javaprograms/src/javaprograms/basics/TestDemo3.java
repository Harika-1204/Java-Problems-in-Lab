package javaprograms.basics;

public class TestDemo3 {
	int a=5;
	int b=6;
	void addition() {
		System.out.println("Addition method:");
		System.out.println(a+b);
	}
	void subtraction() {
		System.out.println("Subtraction method:");
		System.out.println(a-b);
	}
	void multiplication() {
		System.out.println("Multiplication method:");
		System.out.println(a*b);
	}

	public static void main(String[] args) {
		TestDemo3 A= new TestDemo3();
		A.addition();
		A.subtraction();
		A.multiplication();
		
			
		

	}

}
