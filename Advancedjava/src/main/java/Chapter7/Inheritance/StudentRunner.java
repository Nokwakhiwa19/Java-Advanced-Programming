package Chapter7.Inheritance;

public class StudentRunner {

    public static void main(String[] args) {
        Student st = new Student("1234568", "Nkadimeng", "Thandeka", "Python");

        st.displayStudent();

        PartTimeStudent objSt = new PartTimeStudent();
        Student st1 = new Student("1234568", "Nkadimeng", "Thandeka", "Python");
    }
}
