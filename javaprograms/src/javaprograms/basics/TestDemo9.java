package javaprograms.basics;

public class TestDemo9 {
	int age;
	String name;
	String address;
	long phnumber;
	
	public TestDemo9() {
		this(49,"unknown","unknown");
		System.out.println("no arg constructor");
		}
	public TestDemo9(int age,String name,String address,long phnumber) {
		System.out.println("4 arg constructor");
		this.age=age;
		this.name=name;
		this.address=address;
		this.phnumber=phnumber;
	}
	public TestDemo9(int age, String name,String address) {
		this(age,name,address,0);
	
		System.out.println("Two arg constructor called ");

	}
	
	

	public static void main(String[] args) {
		TestDemo9 c1=new TestDemo9();
		c1.show();
		TestDemo9 c2=new TestDemo9(8,"hari","hhn",0);
		
		c2.show();
		TestDemo9 c3=new TestDemo9(23,"nani","unknown");
		c3.show();
		
		
		
		

	}
	void show() {
		
		System.out.println("age is:"+age);
		System.out.println("name is:"+name);
		System.out.println("address is:"+address);
		System.out.println("phnumber is:"+phnumber);
		
		
	}

}
