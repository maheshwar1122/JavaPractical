package day1;

import java.util.Scanner;

public class menuclass {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	    System.out.print("Enter total bill");
	    double bill = scanner.nextDouble();
	    double split = (bill * 1.15) / 3;
	    System.out.printf("Each person pays : $%.2f%n",split);
	    scanner.close();

	}

}
