import java.util.*;

public class StudentManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students (Sorted by Percentage)");
            System.out.println("3. Save to File");
            System.out.println("4. Read from File");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        int[] marks = new int[5];
                        for (int i = 0; i < 5; i++) {
                            System.out.print("Enter mark for subject " + (i + 1) + ": ");
                            marks[i] = sc.nextInt();
                        }

                        Student student = new Student(id, name, marks);
                        students.add(student);

                        System.out.println("Student added successfully!");

                    } catch (InvalidMarksException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter numbers only.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    Collections.sort(students);
                    System.out.println("\n--- Sorted Students ---");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 3:
                    FileManager.saveToFile(students, "students.txt");
                    break;

                case 4:
                    FileManager.readFromFile("students.txt");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}