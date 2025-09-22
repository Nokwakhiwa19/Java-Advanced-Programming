package Chapter7;

public class StudentRunner {
    public static void main(String[] args) {
        Student st = new Student("45698", "Carol", "Smith", "Python");
        Student st1 = new Student("123456", "kelvin","Smith", "Java");
        st.displayDetails();
        System.out.println();
        st1.displayDetails();
    }
}