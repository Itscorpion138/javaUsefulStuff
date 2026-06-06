package com.mycompany.unihomeworks;

/**
 *
 * @author Itscorpion
 */
public class HourlyWorker extends Worker {

    private int numberOfHours;
    private int wage;
    
    public HourlyWorker(String firstName, String lastName, int numberOfHours, int wage) {

        super(firstName, lastName);
        setNumberOfHours(numberOfHours);
        setWage(wage);
        
    }

//       setters
    private void setNumberOfHours(int numberOfHours) {
        if (numberOfHours < 0) {
            numberOfHours = 0;
        }
        this.numberOfHours = numberOfHours;
    }

    private void setWage(int wage) {
        if (wage < 0) {
            wage = 0;
        }
        this.wage = wage;
    }

//       getterrs
    public int getNumberOfHours() {
        return numberOfHours;
    }

    public int getWage() {
        return wage;
    }

//       methods:
    public int getPay() {
        return numberOfHours * wage;
    }
    
    @Override
    public void display() {
//        made firstname and lastName protected to access them here
        System.out.println (lastName + ", " + firstName + " is an hourly worker with pay of  " + getPay()+"$");
    }
    
}
