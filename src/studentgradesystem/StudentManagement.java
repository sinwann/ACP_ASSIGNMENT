import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays to store student data
        String[] names = new String[100];  
        int[] marks = new int[100];  
        int count = 0;  // number of students added

        while (true) {
            // Menu
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Marks");
            System.out.println("3. Remove Student");
            System.out.println("4. View All Students");
            System.out.println("5. Search Student");
            System.out.println("6. Highest Scorer");
            System.out.println("7. Class Average");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) {
                // Add student
                System.out.print("Enter student name: ");
                names[count] = sc.nextLine();
                System.out.print("Enter marks: ");
                marks[count] = sc.nextInt();
                count++;
                System.out.println("Student added successfully!");

            } else if (choice == 2) {
                // Update marks
                System.out.print("Enter student name to update: ");
                String searchName = sc.nextLine();
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (names[i].equalsIgnoreCase(searchName)) {
                        System.out.print("Enter new marks: ");
                        marks[i] = sc.nextInt();
                        System.out.println("Marks updated!");
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Student not found!");

            } else if (choice == 3) {
                // Remove student
                System.out.print("Enter student name to remove: ");
                String removeName = sc.nextLine();
                boolean removed = false;
                for (int i = 0; i < count; i++) {
                    if (names[i].equalsIgnoreCase(removeName)) {
                        // Shift students left
                        for (int j = i; j < count - 1; j++) {
                            names[j] = names[j + 1];
                            marks[j] = marks[j + 1];
                        }
                        count--;
                        removed = true;
                        System.out.println("Student removed!");
                        break;
                    }
                }
                if (!removed) System.out.println("Student not found!");

            } else if (choice == 4) {
                // View all students
                System.out.println("\n--- All Students ---");
                for (int i = 0; i < count; i++) {
                    System.out.println((i + 1) + ". " + names[i] + " - " + marks[i] + " marks");
                }
                if (count == 0) System.out.println("No students added yet.");

            } else if (choice == 5) {
                // Search student
                System.out.print("Enter student name to search: ");
                String search = sc.nextLine();
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (names[i].equalsIgnoreCase(search)) {
                        System.out.println("Found: " + names[i] + " - " + marks[i] + " marks");
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Student not found!");

            } else if (choice == 6) {
                // Highest scorer
                if (count == 0) {
                    System.out.println("No students available.");
                } else {
                    int maxMarks = marks[0];
                    String topStudent = names[0];
                    for (int i = 1; i < count; i++) {
                        if (marks[i] > maxMarks) {
                            maxMarks = marks[i];
                            topStudent = names[i];
                        }
                    }
                    System.out.println("Highest scorer: " + topStudent + " - " + maxMarks + " marks");
                }

            } else if (choice == 7) {
                // Class average
                if (count == 0) {
                    System.out.println("No students available.");
                } else {
                    int sum = 0;
                    for (int i = 0; i < count; i++) {
                        sum += marks[i];
                    }
                    double avg = (double) sum / count;
                    System.out.println("Class average: " + avg);
                }

            } else if (choice == 8) {
                System.out.println("Exiting program. Goodbye!");
                break;

            } else {
                System.out.println("Invalid option. Please choose 1-8.");
            }
        }

        
    }
}
