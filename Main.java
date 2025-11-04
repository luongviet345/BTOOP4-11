public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Nguyen Van A", "a@gmail.com", "SV001");
        Student s2 = new Student("Tran Thi B", "b@gmail.com", "SV002");
        Student s3 = new Student("Le Van C", "c@gmail.com", "SV003");

        Teacher t1 = new Teacher("HV Hoang", "hoanghv@vnu.edu.vn", "GV001", "PhD");
        Advisor a1 = new Advisor("C DUC T", "cdt@vnu.edu.vn");
        Teacher t2 = new Teacher("VU Q TUAN", "tuanqv@vnu.edu.vn", "GV002", "Professor");

        KLTN<Student, Person> kl1 = new KLTN<>(s1, t1, "AI for Healthcare");
        KLTN<Student, Person> kl2 = new KLTN<>(s2, a1, "Blockchain Applications");
        KLTN<Student, Person> kl3 = new KLTN<>(s3, t2, "3D Game Development");

        ListSortable<KLTN<Student, Person>> klList = new ListSortable<>();
        klList.add(kl1);
        klList.add(kl2);
        klList.add(kl3);
        klList.print();
    }
}
