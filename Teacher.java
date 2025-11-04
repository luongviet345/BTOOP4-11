public class Teacher extends Person {
    private String teacherID;
    private String title;

    public Teacher(String fullname, String email, String teacherID, String title) {
        super(fullname, email);
        this.teacherID = teacherID;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Teacher: " + fullname + " (" + title + ", ID: " + teacherID + ", Email: " + email + ")";
    }
}
