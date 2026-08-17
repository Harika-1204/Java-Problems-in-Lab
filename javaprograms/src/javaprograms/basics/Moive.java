package javaprograms.basics;

public class Moive {
	int moiveid;
	String moivename;
	String heroname;
	int rating;
	Moive(){
		this(1);
		
	}
	Moive(int moiveid){
		this(moiveid,"Fidda");
	}
	Moive(int moiveid,String moivename){
		this(moiveid,moivename,"varun");
	}
	Moive(int moiveid,String moivename,String heroname){
		this(moiveid,moivename,heroname,8);
	}
	Moive(int moiveid,String moivename,String heroname,int rating){
		this.moiveid=moiveid;
		this.moivename=moivename;
		this.heroname=heroname;
		this.rating=rating;
		
	}

	public static void main(String[] args) {
		Moive m=new Moive();
		m.display();
		Moive m1=new Moive(2,"RRR","NTR",8);
		m1.display();
		Moive m2=new Moive(3,"Prabhas","Darling",9);
		m2.display();
		

	}
	void display() {
		System.out.println("moive id is:" +moiveid);
		System.out.println("moive name is:" +moivename);
		System.out.println("moive heroname is:" +heroname);
		System.out.println("moive rating is:" +rating);
		
	}

}
