
package Code4_OOP_Person;
import java.text.ParseException;
import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
public class Teacher extends Person{
    private int numberOfClasses;
    private double baseSalary;
    
    public Teacher() {
    }

    public Teacher(String id, String name, Date dateOfBirth, int numberOfClasses, double baseSalary) {
        this.numberOfClasses = numberOfClasses;
        this.baseSalary = baseSalary;
    }

    public int getNumberOfClasses() {
        return numberOfClasses;
    }
    public void setNumberOfClasses(int numberOfClasses) {
        this.numberOfClasses = numberOfClasses;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    @Override
    public double calculateIncome() {
        return numberOfClasses * baseSalary;
    }
    
    @Override
    public void addPerson() {
        super.addPerson();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: "); setId(sc.nextLine());
        System.out.print("Enter Name: "); setName(sc.nextLine());
        System.out.print("Enter Date of Birth (yyyy-MM-dd): ");
        try {
            setDateOfBirth(new SimpleDateFormat("yyyy-MM-dd").parse(sc.nextLine()));
        } catch(ParseException e){ 
            setDateOfBirth(new Date()); 
        }
            System.out.print("Enter number of classes: "); 
            numberOfClasses = sc.nextInt();
            System.out.print("Enter base salary: "); 
            baseSalary = sc.nextDouble();
        }    
    
    @Override
    public boolean updatePerson() {
        super.updatePerson();
        Scanner sc = new Scanner(System.in);
        System.out.print("Update name: ");
        setName(sc.nextLine());
        System.out.print("Update number of classes: ");
        numberOfClasses = sc.nextInt();
        System.out.print("Update base salary: ");
        baseSalary = sc.nextDouble();
        return true;
    }
    
    @Override
     public void displayDetails() {
        super.displayDetails();
        System.out.println("number of classes: " + numberOfClasses + ", Base Salary: " + baseSalary + ", total Income: " + calculateIncome());
    }
}



