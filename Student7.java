
public class Student7 {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Constructor 1
    Student7(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    // Constructor 2
    Student7(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    // Constructor 3
    Student7(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees,
             name.toLowerCase().replace(" ", "") +
             rollNo + "@student.com");
    }

    // Constructor 4
    Student7(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy constructor
    Student7(Student7 s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void setName(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("\nRoll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {

        Student7 s1 = new Student7(101, "Arun");

        Student7 s2 = new Student7(102, "Bala", "Java");

        Student7 s3 = new Student7(103, "Charan",
                                 "Python", 60000);

        Student7 s4 = new Student7(104, "David",
                                 "AI", 70000,
                                 "david@gmail.com");

        Student7 s5 = new Student7(s3);

        System.out.println("Original Student:");
        s3.display();

        System.out.println("\nCopied Student:");
        s5.display();

        // Change original student
        s3.setName("Kumar");

        System.out.println("\nAfter changing original:");
        s3.display();

        System.out.println("\nCopied student remains unchanged:");
        s5.display();
    }
}
