package javamethods;

public class TestDemo {
	String name;
	int id;
	float salary;
	double phnumber;
	String address;
	TestDemo(){
		this("hari");

	}
	TestDemo(String name){
		this(name,1);
		
	}
	TestDemo(String name,int id){
	this(name,id,12333.6f);
	}
	TestDemo(String name,int id,float salary){
		this(name,id,salary,12345678);
	}
	TestDemo(String name,int id,float salary,double phnumber){
		this(name,id,salary,phnumber,"hyd");
	}
	TestDemo(String name,int id,float salary,double phnumber,String address){
		
		this.name=name;
		this.id=id;
		this.salary=salary;
		this.phnumber=phnumber;
		this.address=address;
		display();
	}

	public static void main(String[] args) {
		System.out.println("main method started:");
		TestDemo t=new TestDemo();
		
		

	}
	void display() {
		System.out.println("name is:" +name);
		System.out.println("id is:" +id);
		System.out.println("salary is:" +salary);
		System.out.println("phnumber is:" +phnumber);
		System.out.println("address is:"+address);
		
		
	}

}
