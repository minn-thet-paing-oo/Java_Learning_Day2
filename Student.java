public class Student {
    String name;
    int age;
    String grade;
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Alice";
        student1.age = 20;
        student1.grade = "A";

        Student student2 = new Student();
        student2.name = "Bob";
        student2.age = 22;
        student2.grade = "B";

        Student student3 = new Student();
        student3.name = "Aung";
        student3.age = 23;
        student3.grade = "C";

        Student students[] = new Student[3];
        students[0] = student1;
        students[1] = student2;
        students[2] = student3;

        for (Student student : students) {
            System.out.println("Student Name: " + student.name + ", Age: " + student.age + ", Grade: " + student.grade);
        }
    }
}
