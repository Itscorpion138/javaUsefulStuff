package com.mycompany.unihomeworks;


/**
 *
 * @author Itscorpion
 */
public class Employee {

//    setters
    private void setBaseSalary(int baseSalary) {
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("base salary cant be negetive or zero!!! ");
        }
        this.baseSalary = baseSalary;
    }

    private void setHourlyRate(int hourlyRate) {
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("hourly rate cannot be zero or negetive !!!");
        }
        this.hourlyRate = hourlyRate;
    }

//    fields
    private int baseSalary;
    private int hourlyRate;
    private static int numberOfEmployees;
//    constructors
    public Employee(int baseSalary, int hourlyRate) {
        setBaseSalary(baseSalary);
        setHourlyRate(hourlyRate);
        numberOfEmployees++;
    }

//    getters
    private int getHourlyRate() {
        return hourlyRate;
    }
    private int getbaseSalary() {
        return baseSalary;
    }

//    methods
    public int calculateWage(int extraHours) {
        return baseSalary + (getHourlyRate() * extraHours);
    }
    public int calculateWage() {
        return baseSalary;
    }
    public static void printNumOfEmployees(){
            System.out.println(numberOfEmployees);
    }
    
//    inheritense means to use the keyword "extends" to create a mother-child relationship between classes.
}
