package day2;

import java.util.Scanner;

public class CyberMaze {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Choice (A: Server Room, B: Laser Grid): ");
        String choice = scanner.nextLine().toUpperCase();

        String outcome = switch (choice) {
            case "A" -> "Access Bypassed! Secure data recovered";
            case "B" -> "ALARM TRIGGERED! Lasers lock down system";
            default -> "Invalid path chosen. Security guards appear";
        };

        System.out.println(outcome);

        scanner.close();
    }
}