package Code4_OOP_Person;

import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Student extends Person {

    private double gpa;
    private double tuitionFee;

    public Student() {
    }

    public Student(String id, String name, Date dateOfBirth, double gpa, double tuitionFee) {
        super(id, name, dateOfBirth);
        this.gpa = gpa;
        this.tuitionFee = tuitionFee;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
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
            System.out.print("Enter GPA: "); 
            gpa = sc.nextDouble();
            System.out.print("Enter Tuition Fee: "); 
            tuitionFee = sc.nextDouble();
        }

    @Override
    public boolean updatePerson() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Update name: ");
        setName(sc.nextLine());
        System.out.print("Update GPA: ");
        gpa = sc.nextDouble();
        System.out.print("Update tuition Fee: ");
        tuitionFee = sc.nextDouble();
        return true;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("GPA: " + gpa + ", tuition Fee: " + tuitionFee + ", Scholarship Income: " + calculateIncome());
    }

    @Override
    public double calculateIncome() {
        return (gpa > 3.5) ? tuitionFee * 0.5 : 0.0;
    }
}

