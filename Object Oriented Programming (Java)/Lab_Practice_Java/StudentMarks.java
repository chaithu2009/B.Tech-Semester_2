
import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int marks, total;
        double average, percentage;

        for (int i = 1; i <= 5; i++) {

            total = 0;

            System.out.println("\nEnter details of Student " + i);

            for (int j = 1; j <= 6; j++) {

                System.out.print("Enter marks in Subject " + j + ": ");
                marks = sc.nextInt();

                total = total + marks;
            }

            average = total / 6.0;
            percentage = (total / 600.0) * 100;

            System.out.println("\nStudent " + i + " Results:");
            System.out.println("Total Marks = " + total);
            System.out.println("Average = " + average);
            System.out.println("Percentage = " + percentage + "%");

        }

        sc.close();
    }
}
