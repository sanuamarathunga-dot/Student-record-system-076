import java.util.Scanner;

public class main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {

            System.out.println("\n===== STUDENT RECORD MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Undo Delete");
            System.out.println("7. View Recently Added Students");
            System.out.println("8. Search Student by Name");
            System.out.println("9. Sort Students by ID");
            System.out.println("10. Sort Students by GPA");
            System.out.println("11. Display Top Student");
            System.out.println("12. Total Students");
            System.out.println("13. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Student ID: ");
                    int id = input.nextInt();

                    input.nextLine();

                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Age: ");
                    int age = input.nextInt();

                    input.nextLine();

                    System.out.print("Course: ");
                    String course = input.nextLine();

                    double gpa;

                    do {
                      System.out.print("Enter GPA (0.0 - 4.0): ");
                      gpa = input.nextDouble();

                      if (gpa < 0 || gpa > 4) {
                        System.out.println("Invalid GPA! Please enter a value between 0.0 and 4.0.");
                        }

                    } while (gpa < 0 || gpa > 4);

                    manager.addStudent(new Student(id, name, age, course, gpa));
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    Student s = manager.searchStudent(input.nextInt());

                    if (s != null)
                        System.out.println(s);
                    else
                        System.out.println("Student Not Found!");

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    int uid = input.nextInt();
                    input.nextLine();

                    System.out.print("New Name: ");
                    String uname = input.nextLine();

                    System.out.print("New Age: ");
                    int uage = input.nextInt();
                    input.nextLine();

                    System.out.print("New Course: ");
                    String ucourse = input.nextLine();

                    System.out.print("New GPA: ");
                    double ugpa = input.nextDouble();

                    if (manager.updateStudent(uid, uname, uage, ucourse, ugpa))
                        System.out.println("Updated Successfully!");
                    else
                        System.out.println("Student Not Found!");

                    break;

                case 5:

                    System.out.print("Enter ID: ");
                    if (manager.deleteStudent(input.nextInt()))
                        System.out.println("Deleted Successfully!");
                    else
                        System.out.println("Student Not Found!");

                    break;

                case 6:
                    if (manager.undoDelete())
                        System.out.println("Last deleted student restored!");
                    else
                     System.out.println("Nothing to undo!");
                    break;

                case 7:
                     manager.viewRecentStudents();
                     break;
                case 8:
                    manager.sortStudentsById();
                    break;
                case 9:
                     System.out.println("Thank You!");
                     break;
                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 9);

        input.close();
    }
    
}
