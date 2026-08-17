package javamethods;

public class laptop {
	String name;
	int ram;
	laptop(){
		this("dell");
		System.out.println("no arg constructor");
		
	}
	laptop(String name,int ram){
		this.name=name;
		this.ram=ram;

	}
	laptop(String name){
	this(name,0);
	System.out.println("2arg constructor");
	}

	public static void main(String[] args) {
		laptop l=new laptop();
		l.display();
		laptop l1=new laptop("hp",11);
		l1.display();
		
		
		

	}
	void display() {
		System.out.println("name is"+name);
		System.out.println("ram is"+ram);
		
	}
	

}
