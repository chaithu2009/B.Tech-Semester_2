import java.util.Scanner;

public class IIB_Assignment {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner sc = new Scanner(System.in);

        // Input student details from the user
        System.out.print("Enter Roll Number(AV.SC.U4CSE26xxx): ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Full Name: ");
        String name = sc.nextLine();

        // Input marks for each subject from the user
        System.out.print("Enter Maths Marks: ");
        int maths = sc.nextInt();
        System.out.print("Enter Physics Marks: ");
        int physics = sc.nextInt();
        System.out.print("Enter Computers Marks: ");
        int computers = sc.nextInt();

        // Calculate total marks and percentage
        int total = maths + physics + computers;
        double percentage = (total / 300.0) * 100;

        // Display the student report card
        System.out.println("--------------------------------------------------");
        System.out.println("Author: M Chaitanya Suraj ; AV.SC.U4CSE26139");
        System.out.println("==================================================");
        System.out.println("\n======= STUDENT REPORT CARD =======");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Student Name: " + name);

        System.out.println("\nSubject       Marks       Status");

        System.out.println("Maths         " + maths +
                "           " + (maths >= 35 ? "PASS" : "FAIL"));

        System.out.println("Physics       " + physics +
                "           " + (physics >= 35 ? "PASS" : "FAIL"));

        System.out.println("Computers     " + computers +
                "           " + (computers >= 35 ? "PASS" : "FAIL"));

        System.out.println("-----------------------------------");
        System.out.println("Total Marks: " + total + " / 300");

        System.out.printf("Percentage: %.2f%%%n", percentage);

        if (maths >= 35 && physics >= 35 && computers >= 35) {
            System.out.println("Overall Result: PASS");
        } else {
            System.out.println("Overall Result: FAIL");
        }

        System.out.println("===================================");

        sc.close();
    }
}