class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        int year = 2;
        System.out.println("ID: " + id + ", Name: " + name + ", Year: " + year);
    }
}

public class studentdemo {
    public static void main(String[] args) {
        int batch = 2026;

        Student s1 = new Student(101, "Arjun");
        Student s2 = new Student(102, "Meera");

        s1.display();
        s2.display();
    }
}
