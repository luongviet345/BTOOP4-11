public class Student extends Person {
    private String studentID;

    public Student(String fullname, String email, String studentID) {
        super(fullname, email);
        this.studentID = studentID;
    }

    public String getStudentID() {
        return studentID;
    }

    @Override
    public String toString() {
        return "Student: " + fullname + " (ID: " + studentID + ", Email: " + email + ")";
    }
}