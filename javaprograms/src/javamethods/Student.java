package javamethods;

public class Student {
	int sid;
	String sname;
	String sbranch;
	
	Student(int sid,String sname,String sbranch){
		this.sid=sid;
		this.sname=sname;
		this.sbranch=sbranch;
		
	}
	Student(int sid,String sname,Student s){
		this.sid=sid;
		this.sname=sname;
		this.sbranch=s.sbranch;
	}
	
	
	

	public static void main(String[] args) {
		Student s=new Student(1,"cherry","CSE");
		s.display();
		
	}
	void display() {
		System.out.println("student id is:" +sid);
		System.out.println("student name is:" +sname);
		System.out.println("student branch is:" +sbranch);
	
		}

}
