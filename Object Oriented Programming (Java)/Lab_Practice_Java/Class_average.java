
import java.util.Scanner;

public class Class_average {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int students = 5;
        int subjects = 6;

        int[][] marks = new int[students][subjects];

        int[] total = new int[students];
        double[] average = new double[students];
        double[] percentage = new double[students];

        int[] subjectTotal = new int[subjects];

        double classTotal = 0;

        // Taking marks from students
        for (int i = 0; i < students; i++) {

            System.out.println("\nEnter marks of Student " + (i + 1));

            for (int j = 0; j < subjects; j++) {

                System.out.print("Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();

                total[i] += marks[i][j];

                subjectTotal[j] += marks[i][j];
            }

            average[i] = total[i] / 6.0;
            percentage[i] = (total[i] / 600.0) * 100;

            classTotal += total[i];
        }

        // Displaying individual student results
        System.out.println("\n===== STUDENT RESULTS =====");

        for (int i = 0; i < students; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Total = " + total[i]);
            System.out.println("Average = " + average[i]);
            System.out.println("Percentage = " + percentage[i] + "%");
        }

        // Calculating class average
        double classAverage = classTotal / students;

        System.out.println("\n===== CLASS REPORT =====");

        System.out.println("Class Total Marks = " + classTotal);
        System.out.println("Class Average = " + classAverage);

        // Calculating each subject average
        System.out.println("\n===== SUBJECT-WISE REPORT =====");

        for (int j = 0; j < subjects; j++) {

            double subjectAverage = subjectTotal[j] / 5.0;

            System.out.println("Subject " + (j + 1));
            System.out.println("Subject Average = " + subjectAverage);
        }

        sc.close();
    }
}
