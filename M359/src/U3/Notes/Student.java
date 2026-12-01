package U3.Notes;

public class Student {
    private String name;
    private int gradYear;
    //static var need to be initialized outside of constructor
    static private int numStudents = 0;
    static private String schoolName = "Fremd HS";

    //for any student any incoming year(fresh - senior)
    public Student(String name, int gradYear) {
        this.name = name;
        this.gradYear = gradYear;
        numStudents++;
    }

    //for a new freshie
    public Student(String name){
        this.name = name;
        gradYear = 2030;
        numStudents++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGradYear() {
        return gradYear;
    }

    public void setGradYear(int gradYear) {
        this.gradYear = gradYear;
    }

    //Static methods are called by the class name
    //Student.getNumStudents()
    public static int getNumStudents(){
        return numStudents;
    }

    public boolean equals(Student s){
        //same name & grad year
        return this.name.equals(s.name) && this.gradYear == s.gradYear;
    }
    public String toString(){
        return name + ", grad year: " + gradYear + ", " + numStudents + " in total";
    }


}
