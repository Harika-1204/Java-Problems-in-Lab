package javamethods;

public class Employee {
	String name;
	int id;
	int age;
	String address;
	Employee(){
		this("cherry",1);
		System.out.println("no arg constructor");
		
	}
	Employee(String name,int id,int age,String address){
		System.out.println("4args constructor");
		
		this.name=name;
		this.id=id;
		this.age=age;
		this.address=address;
		
	}
	Employee(String name,int id){
	this(name,id,0,"0");
	}

	



	public static void main(String[] args) {
		Employee e=new Employee();
		e.show();
		Employee e1=new Employee("madhu",5,0,"npt");
		e1.show();
		Employee e2=new Employee("appu",2,12,"ndgm");
		e2.show();
		
		
	}
	void show() {
		System.out.println("name is"+name);
		System.out.println("id is"+id);
		System.out.println("age is"+age);
		System.out.println("address is"+address);
		
		
		
	}

}
