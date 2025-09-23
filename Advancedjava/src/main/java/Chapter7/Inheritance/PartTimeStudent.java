package Chapter7.Inheritance;

public class PartTimeStudent extends Student {
    private boolean employed;

    public PartTimeStudent() {
        super("000000", "DefaultLast", "DefaultFirst", "Undeclared");
        this.employed = false;
    }

    public PartTimeStudent(boolean employed) {
        super("000000", "DefaultLast", "DefaultFirst", "Undeclared");
        this.employed = employed;
    }

    public PartTimeStudent(boolean employed, String stNumber, String lastname, String firstname, String major) {
        super(stNumber, lastname, firstname, major);
        this.employed = employed;
    }

    public boolean isEmployed() {
        return employed;
    }

    public void setEmployed(boolean employed) {
        this.employed = employed;
    }

    @Override
    public void displayStudent() {
        super.displayStudent();
        System.out.println("Employed: " + (employed ? "Yes" : "No"));
    }
}

