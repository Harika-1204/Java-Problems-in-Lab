package operations;

public class TestTen {

	public static void main(String[] args) {
		int a=5;
		int b=10;
		int c=4;
		int n=8;
		int max=(a>b)?((a>c)?a:c):((b>c)?b:c);
		String k=(n%2==0)?"even":"odd";
		System.out.println(k);
		System.out.println(max);
	}

}
