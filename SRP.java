class Student {

    private String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
class StudentPrinter {

    public void print(Student student) {
        System.out.println("Student Name: " + student.getName());
    }
}
class StudentRepository {

    public void save(Student student) {
        System.out.println("Saving " + student.getName() + " to database...");
    }
}

public class SRP {

    public static void main(String[] args) {

        Student student = new Student("Bibek");

        StudentPrinter printer = new StudentPrinter();
        printer.print(student);

        StudentRepository repository = new StudentRepository();
        repository.save(student);
    }
}
