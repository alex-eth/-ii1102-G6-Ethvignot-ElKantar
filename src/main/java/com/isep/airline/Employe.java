package com.isep.airline;
import java.time.LocalDate;

public abstract class Employe extends Personne {

    protected int employeeNumber;
    protected LocalDate hireDate;
    public Employe(String id, String name, String address, String contact,
                   int employeeNumber, LocalDate hireDate) {
        super(id, name, address, contact);
        this.employeeNumber = employeeNumber;
        this.hireDate = hireDate;
    }


    public abstract String getRole();
    public void getInfos() {
        super.getInfos();
        System.out.println("Employee number: " + employeeNumber);
        System.out.println("Hire date: " + hireDate);
        System.out.println("Role: " + getRole());
    }


    public int getEmployeeNumber() { return employeeNumber; }
    public void setEmployeeNumber(int employeeNumber) { this.employeeNumber = employeeNumber; }
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

}

