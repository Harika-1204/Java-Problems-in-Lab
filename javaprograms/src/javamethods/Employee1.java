//create a class employee take fields,id,name,salary
//take 4 constructors,noarg,onearg,twoarg,threearg.
//using this()call and take one method display() and printdetails.

package javamethods;

public class Employee1 {
	int id;
	String name;
	double salary;
	int experience;
	
	Employee1(){
		this(1);
	}
	
	Employee1(int id){
		this(id,"madhu");
	}
	Employee1(int id,String name){
		this(id,name,12000);
	}
	Employee1(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
		display();
	}
	
	
	

	public static void main(String[] args) {
		Employee1 e=new Employee1();


	}
	void display() {
		System.out.println("id is:"+id);
		System.out.println("name is:"+name);
		System.out.println("salary is:"+salary);
		
		
		
	}

}
