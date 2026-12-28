import java.util.Scanner;

class Assignment2A {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner sc = new Scanner(System.in);
        
        // Input dinner details from the user
        System.out.print("Enter Restaurant Name: ");
        String restaurant = sc.nextLine();
        
        System.out.print("Enter Total Bill Amount: ");
        double bill = sc.nextDouble();

        System.out.print("Enter Tip Percentage: ");
        double tipPercent = sc.nextDouble();

        System.out.print("Enter Number of People: ");
        int people = sc.nextInt();
        
        // Calculate tip, total bill, and amount owed by each person
        double tip = bill * tipPercent / 100;
        double total = bill + tip;
        double eachPerson = total / people;
        
        // Display the dinner receipt
        System.out.println("--------------------------------------------------");
        System.out.println("Author: M Chaitanya Suraj ; AV.SC.U4CSE26139");
        System.out.println("==================================================");
        System.out.println("----- DINNER RECEIPT -----");
        System.out.println("==================================================");
        System.out.println("Restaurant: " + restaurant);
        System.out.println("--------------------------------------------------");
        System.out.println("---Bill Breakdown---");
        System.out.println("Base Bill: Rs. " + bill);
        System.out.println("Tip Amount: Rs. " + tip);
        System.out.println("Final Bill: Rs. " + total);
        System.out.println("--------------------------------------------------");
        System.out.println("---Payment Details---");
        System.out.println("Number of People: " + people);
        System.out.printf("Each Person Owes: Rs. %.2f%n", eachPerson);
        
        // Close the scanner to prevent resource leaks
        sc.close();
    }
}
