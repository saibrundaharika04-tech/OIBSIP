public class Student {

    String name;
    String rollNumber;

    public Student(String name, String rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public void displayStudent() {
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNumber);
    }
}