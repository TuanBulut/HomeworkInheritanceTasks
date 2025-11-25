package task1_basic_inheritance;

import java.util.Scanner;

class Person {
    protected String surname;
    protected String firstName;
    protected String street;
    protected String zipCode;
    protected String city;

    public void initialize() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Entering Person Data ---");
        System.out.print("Enter Surname: ");
        surname = scanner.nextLine();
        System.out.print("Enter First Name: ");
        firstName = scanner.nextLine();
        System.out.print("Enter Street: ");
        street = scanner.nextLine();
        System.out.print("Enter ZIP Code: ");
        zipCode = scanner.nextLine();
        System.out.print("Enter City: ");
        city = scanner.nextLine();
    }
    public void print() {
        System.out.println("\n--- Person Data ---");
        System.out.println("Name: " + firstName + " " + surname);
        System.out.println("Address: " + street + ", " + zipCode + " " + city);
    }
}