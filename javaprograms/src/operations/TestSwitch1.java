package operations;

import java.util.Scanner;

public class TestSwitch1 {

	public static void main(String[] args) {
		System.out.println("Welcome to Vegetables&Friuts Market");
		Scanner sc=new Scanner(System.in);
		int total=0;
		String yn;
	do {
		System.out.println("Enter category:");
		String catg=sc.next();
		
		switch (catg) {
		case "Fruits":
			System.out.println("Enter item:");
			String item=sc.next();
			switch (item) {
			case "Apple":
			System.out.println("Apple price is:250 per kg");
			total+=250;
			break;
			case "Banana":
				System.out.println("Banana price is 100 per kg");
				total=+100;
				break;
			case "Grapes":
				System.out.println("Grapes price is 50 per kg");
				total=+50;
				break;
			case "Mango":
				System.out.println("Mango is 120 per kg");
				total=+120;
				break;
			case "kivi":
				System.out.println("kivi price is 200 per kg");
				total=+200;
				break;
		    default:
				System.out.println("Entered items is not avaliable");
			}System.out.println("Total price:" +total);
				break;
			case "Vegetables":
				System.out.println("Enter item:");
				String item1=sc.next();
				switch(item1) {
				case "Tomato":
				System.out.println("Tomato price is 50 per kg");
				total+=50;
				break;
				case "Potato":
				System.out.println("Potato price is 40 per kg");
				total+=50;
				break;
				case "Ladysfinger":
				System.out.println("Ladysfinger price is 80 per kg");
				total+=50;
				break;
				case "chillies":
					System.out.println("chillies price is 45 per kg");
					total+=45;
					break;
				case "Brinijal":
					System.out.println("Brinijal price is 35 per kg");
					total+=50;
					break;
				default:
					System.out.println("Enterd items is not available");
				}System.out.println("Total price:" +total);
		}System.out.println("Do you want continue (y/n");
				yn=sc.next();
				}while(yn.equalsIgnoreCase("y"));
	System.out.println("Total Amount:" +total);
	}
}

