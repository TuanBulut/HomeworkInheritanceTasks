package task1_basic_inheritance;

import java.util.Scanner;

class Staff extends Person {
    private String education;
    private String position;

    public void initialize1() {
        super.initialize();

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Entering Staff Specific Data ---");
        System.out.print("Enter Education: ");
        education = scanner.nextLine();
        System.out.print("Enter Position: ");
        position = scanner.nextLine();
    }

    public void print1() {
        super.print();
        System.out.println("--- Staff Specific Data ---");
        System.out.println("Education: " + education);
        System.out.println("Position: " + position);
    }
}