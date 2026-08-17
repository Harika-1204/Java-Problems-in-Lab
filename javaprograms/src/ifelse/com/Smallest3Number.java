package ifelse.com;

public class Smallest3Number {

	public static void main(String[] args) {
		int a=3;
		int b=10;
		int c=5;
		if(a<b && b<c) {
			System.out.println("a");
		}else if(a<c) {
			System.out.print("b");
		} 
		else {
			System.out.println("c");
		}

	}

}
