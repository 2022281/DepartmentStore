/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package departmentstore;

/**
 *
 * @author aldol
 */
public class Employee {
    private String firstName;
    private String lastName;
    private String gender;
    private String email;
    private boolean salary;
    private String department;
    private String position;
    private String job;
    private String tittle;
    private String company;
    
    public Employee(String firstName,
            String lastName, 
            String gender, 
            String email,
            boolean salary, 
            String department, 
            String position, 
            String job, 
            String tittle, 
            String company ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
        this.department = department;
        this.position = position;
        this.job = job;
        this.tittle = tittle;
        this.company = company;
    }
    
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getGender() { return gender; }
    public String getEmail() { return email; }
    public boolean getSalary() { return salary; }
    public String getDepartment() { return department;}
    public String getPosition() { return position; }
    public String getJob() { return job; }
    public String getTittle() { return tittle; }
    public String getCompany() { return company; }
    
    @Override
    public String toString() {
        return "FirstName:" + firstName 
                + ", LastName:" + lastName 
                + ", Gender:" + gender 
                + ", Email:" + email
                + ", Salary:" + salary 
                + ", Department:" + department 
                + ", Position:" + position 
                + ", Job:" +job 
                + ", Tittle:" + tittle 
                + ", Company:" + company;
    }
}
