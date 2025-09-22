package Chapter7.Inheritance;

class Student {
    String stNumber;
    String firstname;
    String lastname;
    String major;

    public Student(String stNum, String firtname, String lastname, String major){
        this.stNumber = stNum;
        this.firstname = firtname;
        this.lastname = lastname;
        this.major=major;

    }
//

    public void displayDetails(){
        System.out.println("Student Number:" + this.stNumber + " " + "firsftname: " + this.firstname + " " + "lastname: " + this.lastname + "(" + this.stNumber + ")");
        System.out.println("Major: " + this.major);
    }

}


