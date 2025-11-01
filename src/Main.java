import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Collections;
import java.util.Comparator;
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new
                InputStreamReader(

                Objects.requireNonNull(Main.class.getResourceAsStream("/students.csv"))))) {
                        String line;
             br.readLine(); // Skip the header line
 while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            int studentId = Integer.parseInt(data[0]);
            String name = data[1];
            int age = Integer.parseInt(data[2]);
            double grade = Double.parseDouble(data[3]);
            students.add(new Student(studentId, name, age, grade));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    System.out.println("List of students:");
        for (Student s : students) {
        System.out.println(s);
    }
boolean hasDuplicates = false;
        for(int i = 0; i < students.size(); i++){
            for(int j = i + 1; j < students.size(); j++){
                if(students.get(i). equals(students.get(j))){
                    hasDuplicates = true;
                    break;
                }
            }
            if(hasDuplicates) break;
        }
        System.out.println("Duplicates found: " + hasDuplicates);
        Collections.sort(students); //
        System.out.println("Sort by grade:");
        students.forEach(System.out::println);

        Student.sortByName(students); // koristi Comparator
        System.out.println("\nSort by name:");
        students.forEach(System.out::println);

        students.sort(Student.sortByGradeThenName());
        System.out.println("Sort by grade and then name: ");
        for(Student s : students){
            System.out.println(s);
        }

}
}