
package Code4_OOP_Person;
import java.util.Scanner;
public class Processor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PersonList list = new PersonList();
        while(true) {
            System.out.println("\n---- MENU ----");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. Update Person by ID");
            System.out.println("4. Detele Person by ID ");
            System.out.println("5. Find Person by ID");
            System.out.println("6. Display All");
            System.out.println("7. Find Person with Highest Income");
            System.out.println("8. Count Students and Teachers");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
                case 1 ->{
                    Student s = new Student();
                    s.addPerson();
                    list.addPerson(s);
                }
            }
        }
    }
    
}
