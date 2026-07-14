import java.util.LinkedList;
import java.util.Queue;

public class RecentStudentsQueue {

    private Queue<Student> recentStudents = new LinkedList<>();

    public void enqueue(Student student) {
        recentStudents.offer(student);
    }

    public void displayRecentStudents() {
        if (recentStudents.isEmpty()) {
            System.out.println("No recently added students.");
            return;
        }

        System.out.println("Recently Added Students:");

        for (Student student : recentStudents) {
            System.out.println(student);
            System.out.println("----------------------");
        }
    }
}