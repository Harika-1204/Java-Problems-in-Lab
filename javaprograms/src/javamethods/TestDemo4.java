//no args constructor
package javamethods;

public class TestDemo4 {
	String name;
	int rollno;
	String branch;
	long phnumber;
	String address;
	TestDemo4(){
		name="harika";
		rollno=53;
		branch="CSE";
		phnumber=897654321;
		address="npt";
	}
	

	public static void main(String[] args) {
		System.out.println("main method started");
		TestDemo4 t=new TestDemo4();
		t.display();
		

	}
	void display() {
		
		System.out.println("Name is:" +name);
		System.out.println("Rollno is:" +rollno);
		System.out.println("Branch is:" +branch);
		System.out.println("phone number is:" +phnumber);
		System.out.println("Address is:" +address);
		System.out.println("main method ended");
	}

}
