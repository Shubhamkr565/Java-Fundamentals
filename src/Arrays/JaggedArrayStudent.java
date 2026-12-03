package Arrays;

public class JaggedArrayStudent {

    private String Name;
    private int Roll;
    private String Subject;
    private int marks;

    JaggedArrayStudent(){

    }

    JaggedArrayStudent(String Name, int Roll, String Subject, int marks){
        this.marks = marks;
        this.Name = Name;
        this.Roll = Roll;
        this.Subject = Subject;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getRoll() {
        return Roll;
    }

    public void setRoll(int roll) {
        Roll = roll;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
