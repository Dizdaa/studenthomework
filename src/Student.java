import javax.swing.text.html.parser.TagElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Student implements Comparable<Student> {
    int studentID;
    String name;
    int age;
    Double grade;

    public Student(int studentID,String name,int age, Double grade){
        this.studentID = studentID;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setGrade(Double grade) {
        this.grade = grade;
    }
    public int getStudentID() {
        return studentID;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public Double getGrade(){
        return grade;
    }
    @Override
    public String toString(){
    return String.format("ID: %d, Name: %s, Age: %d, Grade: %f",
            studentID, name, age, grade);
    }
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return this.studentID == student.studentID;
    }
    public static void sort(ArrayList<Student> students){
        students.sort(Comparator.comparing(Student::getName));
    }
        @Override
        public int compareTo(Student o){
        return Double.compare(o.grade, this.grade);
        }
        public static void sortByName(ArrayList<Student> students){
        students.sort(Comparator.comparing(Student::getName));
        }
        public static Comparator<Student> sortByGradeThenName(){
        return Comparator.comparingDouble(Student::getGrade).thenComparing(Student::getName);
        }
    }


