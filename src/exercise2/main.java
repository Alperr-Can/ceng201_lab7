package exercise2;

public class main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");
        int[] grades = {80, 95, 65};
        for (int grade : grades) {
            Student gradedStudent = waitingQueue.dequeue();
            if (gradedStudent != null) {
                studentList.updateGrade(gradedStudent.studentId, grade);
                System.out.println(gradedStudent.name + " graded: " + grade);
            }
        }

        waitingQueue.display();

        System.out.println("\n--- Search exercise2.Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("exercise2.Student found: " + found);
        }

        System.out.println("\n--- Delete exercise2.Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("exercise2.Student 24444005 deleted successfully.");
        }

        studentList.displayForward();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
    }
}