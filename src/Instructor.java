public class Instructor extends Person {
    private double salary;

    // Constructor
    public Instructor(String name, long yearOfBirth, double salary) {
        super(name, yearOfBirth);  // Call superclass constructor
        this.salary = salary;
    }

    // Override printInformation method
    @Override
    public void printInformation() {
        super.printInformation();  // Print name and year
        System.out.println("Salary: $" + salary);
    }
}
