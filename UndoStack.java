import java.util.Stack;

public class UndoStack {

    private Stack<Student> deletedStudents = new Stack<>();

    // Save deleted student
    public void push(Student student) {
        deletedStudents.push(student);
    }

    // Restore last deleted student
    public Student pop() {
        if (!deletedStudents.isEmpty()) {
            return deletedStudents.pop();
        }
        return null;
    }

    public boolean isEmpty() {
        return deletedStudents.isEmpty();
    }
}
