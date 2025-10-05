import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Number of students: ");
        int numStudents = input.nextInt();
        input.nextLine(); // لتجاوز newline بعد nextInt

        // array to store student names
        String[] names = new String[numStudents];
        // arry to store 3 subjects of each student
        int[][] grades = new int[numStudents][3];

        // enter student names and marks
        for (int i = 0; i < numStudents; i++) {
            System.out.print("enter student name ? " + (i + 1) + ": ");
            names[i] = input.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.print("what is the mark ? " + (j + 1) + ": ");
                grades[i][j] = input.nextInt();
            }
            input.nextLine(); // لتجاوز newline بعد كل مجموعة علامات
        }

        //show students marks
        System.out.println("\n Student and their marks:");
        for (int i = 0; i < numStudents; i++) {
            System.out.print(names[i] + ": ");
            for (int j = 0; j < 3; j++) {
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();
        }

        input.close();
    }
}
