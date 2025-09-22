package Chapter7;

public class Student {
    String stNumber;
    String firstname;
    String lastname;
    String major;

    /*public Student(){
        this.stNumber = "45698";
        this.firstname= "Carol";
        this.lastname = "Smith";
        this.major= "python";
    }*/

    public Student(String stNum, String firtname, String lastname, String major){
        this.stNumber = stNum;
        this.firstname = firtname;
        this.lastname = lastname;
        this.major=major;

    }
    public void displayDetails(){
        System.out.println("Student Number:" + this.stNumber + " " + "firsftname: " + this.firstname + " " + "lastname: " + this.lastname + "(" + this.stNumber + ")");
        System.out.println("Major: " + this.major);
    }

}

