package operations;

public class TestDemo2 {

	public static void main(String[] args) {
	int a=5;
	int r=++a + a++ + --a+a-- + ++a;
	System.out.println("a is:"+a);
	System.out.println("r is:"+r);
	int x=2;
	int y=x++ + ++x +x++ +--x+x--+ ++x;
	System.out.println(y);
	System.out.println(x);
	}

}
