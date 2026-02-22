public class Student extends Person {
    private String major;

    // Constructor
    public Student(String name, long yearOfBirth, String major) {
        super(name, yearOfBirth);  // Call superclass constructor
        this.major = major;
    }

    // Override printInformation method
    @Override
    public void printInformation() {
        super.printInformation();  // Print name and year
        System.out.println("Major: " + major);
    }
}
