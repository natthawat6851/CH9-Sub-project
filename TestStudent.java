public class TestStudent {
    public static void main(String[] args) {
        Student s1 = new Student(68, "Somchai", 3.42);
        Student s2 = new Student(69, "Somnamna", 3.42);
        Student s3 = new Student(70, "Somsakud", 3.00);

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        IO.println(s1.getInfo());
        s1.gender = true;
    }
}
