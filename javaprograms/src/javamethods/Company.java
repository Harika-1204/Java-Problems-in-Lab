package javamethods;

public class Company {
	String companyname;
	String companylocation;
	Company(String companyname,String companylocation){
		this.companyname=companyname;
		this.companylocation=companylocation;
		
	}
}
	class employee extends Company{
		int empid;
		String empname;
		employee(String companyname,String companylocation,int empid,String empname){
			super(companyname,companylocation);
			this.empid=empid;
			this.empname=empname;
			
		}
	

	public static void main(String[] args) {
		employee e1=new employee("Wipro","hyd",1,"Harika");
		e1.display();
		
	}
	void display() {
		System.out.println("Employee company name is:"+companyname);
		System.out.println("Employee company location is:"+companylocation);
		System.out.println("Employee id is:"+empid);
		System.out.println("Employee name is:"+empname);
		
	}

}
