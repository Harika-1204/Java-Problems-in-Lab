package operations;
import java.util.Scanner;

public class PassengerTicket {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age:");
		int age=sc.nextInt();
		
		if (age < 5) {
		System.out.println("Ticket type is Free ticket");
		System.out.println("Fare is 0Rs");
	}else if(age>=5 && age<=12) {
		System.out.println("Ticket type is Child ticket");
		System.out.println("Fare is 20Rs");
	}else if(age>=13 && age<=59) {
		System.out.println("Ticket type is Regular ticket");
		System.out.println("Fare is 50Rs");
	}else {
		System.out.println("Ticket is Senior citizen ticket");
		System.out.println("Fare is 30Rs");
	}
		
		

	}

}
