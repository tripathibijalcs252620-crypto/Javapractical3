
class InvalidMarksException extends Exception {

    public InvalidMarksException(String message) {
        super(message);
    }
}


class Student {

    public void checkMarks(int marks) throws InvalidMarksException {

        if (marks < 0) {
            throw new InvalidMarksException("Marks cannot be negative.");

        } else if (marks > 100) {
            throw new InvalidMarksException("Marks cannot be greater than 100.");

        } else {
            System.out.println("Marks entered successfully: " + marks);
        }
    }
}


public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        try {
            student.checkMarks(85);     
        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            student.checkMarks(-20);   
        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            student.checkMarks(120);    
        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
