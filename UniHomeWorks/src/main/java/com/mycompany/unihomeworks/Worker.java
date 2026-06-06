package com.mycompany.unihomeworks;

/**
 *
 * @author Itscorpion
 */
abstract public class Worker {

    protected String firstName;
    protected String lastName;

    public Worker(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void display() {
        System.out.println("Workers name and last name: " + firstName + " " + lastName);
    }

}
