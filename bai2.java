class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Họ tên: " + name);
        System.out.println("Tuổi: " + age);
    }
}

class Student extends Person {
    private String studentId;
    private double averageScore;

    public Student(String name, int age, String studentId, double averageScore) {
        super(name, age);
        this.studentId = studentId;
        this.averageScore = averageScore;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mã sinh viên: " + studentId);
        System.out.println("Điểm trung bình: " + averageScore);
        System.out.println("-------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- THÔNG TIN SINH VIÊN ---");
        Student student = new Student("Dương Gia Huy", 24, "SV001", 8.5);
        student.displayInfo();
    }
}