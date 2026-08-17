package javaprograms.basics;
import java.util.Scanner;


public class TestDemo7 {
	Scanner sc=new Scanner(System.in);
	void subject() {
		System.out.print("enter the name:");
		String name=sc.next();
		System.out.println("enter the roll no:");
		int rollno=sc.nextInt();
		
		System.out.println("mathematics marks:");
		int mathematics=sc.nextInt();
		System.out.println("science marks:");
		int science=sc.nextInt();
		System.out.println("engilsh marks:");
		int engilsh=sc.nextInt();
		System.out.println("social marks:");
		int social=sc.nextInt();
		System.out.println("telugu marks:");
		int telugu=sc.nextInt();
		System.out.println("name" +name);
		System.out.println("roll no" +rollno);
		System.out.println("mathematics" +mathematics);
		System.out.println("science" +science);
		System.out.println("engilsh" +engilsh);
		System.out.println("social" +social);
		System.out.println("telugu" +telugu);
		System.out.println("Totalmarks:" +Totalmarks(name,rollno,mathematics,science,engilsh,social,telugu));
		System.outprintl("TotalmarksPercentage:" +TotalmarksPercentage(name,rollno,mathematics,science,engilsh,social,telugu));
		}

	public static void main(String[] args) {
		Totalmarks(String name,int rollno,int mathematics)
	

	}

}
