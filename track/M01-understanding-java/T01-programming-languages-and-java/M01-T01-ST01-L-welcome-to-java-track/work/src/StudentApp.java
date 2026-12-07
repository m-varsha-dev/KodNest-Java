public class StudentApp {
    public static void main(String[] args) {
        StudentRecord s1 = new StudentRecord();

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.height);
    }
}

class StudentRecord {
    String name;
    int age;
    double height;

    void study() {
        System.out.println("Studying...");
    }

    void sleep() {
        System.out.println("Sleeping");
    }

}
