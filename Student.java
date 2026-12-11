public class Student {

    String name;
    int id;

    Student(String n, int i) {
        name = n;
        id = i;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Dipto Roy", 101);
        System.out.println("Student Information:");
        System.out.println("Name: " + s1.name);
        System.out.println("ID: " + s1.id);
    }
}
