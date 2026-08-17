package javamethods;

public class Moive {
	String name;
	String hero;
	String heroine;
	String producer;
	String director;
	double budget;
	Moive(){
		this("RRR","NTR");
		System.out.println("moive is constructor:");
		}
	Moive(String name,String hero){
		this(name,hero,"Alia bata");
	}
	Moive(String name,String hero,String heroine){
		this(name,hero,heroine,"Rajamouli");
	}
	Moive(String name,String hero,String heroine,String producer){
		this(name,hero,heroine,producer,"dannaya");
	}
	Moive(String name,String hero,String heroine,String producer,String director){
		this(name,hero,heroine,producer,director,320000000.00);
	}
	Moive(String name,String hero,String heroine,String producer,String director,double budget){
		this.name=name;
		this.hero=hero;
		this.heroine=heroine;
		this.producer=producer;
		this.director=director;
		this.budget=budget;
		
	}
	

	public static void main(String[] args) {
		Moive m=new Moive();
		m.show();
		

	}
	void show() {
		System.out.println("name is:"+name);
		System.out.println("hero is:"+hero);
		System.out.println("heroine is:"+heroine);
		System.out.println("producer is:"+producer);
		System.out.println("director is:"+director);
		System.out.println("budget is:"+budget);
		
	}
	
 

}
