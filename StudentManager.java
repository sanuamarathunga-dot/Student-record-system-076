import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();
    Queue<Student> recentStudents = new LinkedList<>();
    private UndoStack undoStack = new UndoStack();
    

    public StudentManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {

    if (searchStudent(student.getId()) != null) {
        System.out.println("Student ID already exists!");
        return;
    }

    students.add(student);
    recentStudents.add(student);
    System.out.println("Student Added Successfully!");
}

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
            System.out.println("----------------------");
        }
    }

    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean deleteStudent(int id) {
    Student student = searchStudent(id);

    if (student != null) {
        undoStack.push(student);   // Save before deleting
        students.remove(student);
        return true;
    }

    return false;
    }

    public boolean undoDelete() {
    Student student = undoStack.pop();

    if (student != null) {
        students.add(student);
        return true;
    }

    return false;
}

    public boolean updateStudent(int id, String name, int age, String course, double gpa) {
        Student student = searchStudent(id);

        if (student != null) {
            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            student.setGpa(gpa);
            return true;
        }

        return false;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
   
    public void viewRecentStudents() {

    if (recentStudents.isEmpty()) {
        System.out.println("No recently added students.");
        return;
    }

    System.out.println("\n===== RECENTLY ADDED STUDENTS =====");

    for (Student s : recentStudents) {
        System.out.println(s);
    }
}
    public void sortStudentsById() {

    for (int i = 0; i < students.size() - 1; i++) {

        for (int j = 0; j < students.size() - i - 1; j++) {

            if (students.get(j).getId() > students.get(j + 1).getId()) {

                Student temp = students.get(j);
                students.set(j, students.get(j + 1));
                students.set(j + 1, temp);

            }

        }

    }

    System.out.println("Students sorted by ID successfully!");

}
    public void searchStudentByName(String name) {

    boolean found = false;

    for (Student student : students) {

        if (student.getName().equalsIgnoreCase(name)) {
            System.out.println(student);
            found = true;
        }

    }

    if (!found) {
        System.out.println("Student not found!");
    }
}
    public void sortStudentsByGPA() {

    for (int i = 0; i < students.size() - 1; i++) {

        for (int j = 0; j < students.size() - i - 1; j++) {

            if (students.get(j).getGpa() < students.get(j + 1).getGpa()) {

                Student temp = students.get(j);
                students.set(j, students.get(j + 1));
                students.set(j + 1, temp);

            }

        }

    }

    System.out.println("Students sorted by GPA.");
}
    public void displayTopStudent() {

    if (students.isEmpty()) {
        System.out.println("No students available.");
        return;
    }

    Student top = students.get(0);

    for (Student student : students) {

        if (student.getGpa() > top.getGpa()) {
            top = student;
        }

    }

    System.out.println("Top Student");
    System.out.println(top);
}
    public void totalStudents() {
    System.out.println("Total Students : " + students.size());
}
}