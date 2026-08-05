package com.superx.Model;

public class Employee {

    int id;
    String Name;
    double Salary;

    public Employee(int id,String Name,double Salary){
        this.id=id;
        this.Name=Name;
        this.Salary=Salary;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }
    
}
