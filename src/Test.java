public class Test {
    public static void main(String[] args) {

        // Create a Student object
        Student student1 = new Student("Bek", 2006, "Information Technology");

        // Create an Instructor object
        Instructor instructor1 = new Instructor("Dr. Smith", 1980, 75000.00);

        // Test printInformation()
        System.out.println("Student Information:");
        student1.printInformation();

        System.out.println("\nInstructor Information:");
        instructor1.printInformation();
    }
}
