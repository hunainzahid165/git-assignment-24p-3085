
public class Student {

    String name;
    String rollNumber;
    double marks;

    // Constructor
    public Student(String name, String rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Calculate average marks
    public double average() {
        return marks;
    }

public String grade() {

    if (marks >= 90) {

     

        return "A";
    } else if (marks >= 70) {
        return "B";
    } else if (marks >= 60) {
        return "C";
    } else {
        return "F";
    }
}
}