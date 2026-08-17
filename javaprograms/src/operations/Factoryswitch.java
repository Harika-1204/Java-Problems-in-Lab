package operations;

import java.util.Scanner;

public class Factoryswitch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();

		switch (num)

		{
		case 12: {

			for (int i = 1; i <= num; i++) {
				if (num % i == 0) {
					System.out.println(i);
				}
			}
		}
		}System.out.println("Invalid number");
	}
}
