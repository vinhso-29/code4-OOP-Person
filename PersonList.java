
package Code4_OOP_Person;
import java.util.ArrayList;
public class PersonList {
    private ArrayList<Person> personlist = new ArrayList<>();
    
    public void addPerson(Person p) 
    {
        personlist.add(p);
    }
    
    public boolean updatePersonById(String id, Person updated) {
        for(int i=0; i < personlist.size(); i++) {
            if(personlist.get(i).getId().equals(id)) {
                personlist.set(i, updated);
                return true;
            }
        }
        return false;
    }
    
    public boolean detelePersonById(String id) {
        return personlist.removeIf(p -> p.getId().equals(id));
    }
    
    public Person findPersonById(String id) {
        for(Person p : personlist) 
            if(p.getId().equals(id)) 
                return p;
        return null;
    }
    
    public void displayAll() {
        for(Person p : personlist) 
            p.displayDetails();
            System.out.println("-------------------");
    }
    
    public ArrayList<Student> findTop3Student() {
        ArrayList<Student> sList = new ArrayList<>();
        for(Person p : personlist) 
            if(p instanceof Student s)
                sList.add(s);
        sList.sort((a,b)->Double.compare(b.getGpa(), a.getGpa()));
        return new ArrayList<>(sList.subList(0, Math.min(3, sList.size())));
    }
    
    public Teacher findTeacherWithHightesIncome() {
        Teacher top = null;
        double max = 0;
        for(Person p : personlist)
            if(p instanceof Teacher t && t.calculateIncome() > max) {
                max = t.calculateIncome();
                top = t;
            } 
        return top;
    }
    
    public ArrayList<Student> findStudentWithScholarships() {
        ArrayList<Student> res = new ArrayList<>();
        for(Person p : personlist) 
            if(p instanceof Student s && s.getGpa() > 3.5)
                res.add(s);
        return res;
    }
    
    public void countPersons() {
        long st = personlist.stream().filter(p -> p instanceof Student).count();
        long tc = personlist.stream().filter(p -> p instanceof Teacher).count();
        System.out.println("Total Students: " + st + ", Total Teacher: " + tc);
    }
    
    public ArrayList<Person> getList() {
        return personlist;
    }
}
