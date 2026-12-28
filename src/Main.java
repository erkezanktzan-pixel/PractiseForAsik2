import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;


public class Main {
    public static void main(String[] args){
        Employee e1 = new Employee("John","Lennon","Teacher",27045.78);
        Employee e2 = new Employee("George","Harrison","Programmer",50000);
        Student s1 = new Student("Ringo","Starr",2.0);
        Student s2 = new Student("Paul","McCartney",3.5);

        ArrayList<Person> people = new ArrayList<>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people){
        for(Person p : people){
            String money = String.format(Locale.US,"%.2f",p.getPaymentAmount());
            System.out.println(p + " earns " + money + " tenge");
        }
    }
}
