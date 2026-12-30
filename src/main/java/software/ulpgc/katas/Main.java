package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main(){
        Student student = new Student("Beatriz", LocalDate.of(2005, 12, 22));
        System.out.println(student.age());
    }
}
