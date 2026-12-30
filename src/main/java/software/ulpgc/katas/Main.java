package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main(){
        Person person = new Person ("Beatriz", LocalDate.of(2005,12,22));
        System.out.println(person.age());

    }
}
