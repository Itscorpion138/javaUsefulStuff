package com.mycompany.unihomeworks;

/**
 *
 * @author Itscorpion
 */
public class PieceWorker extends Worker {

    private int numberOfPieces;
    private int wage;
    
    public PieceWorker(String firstName, String lastName, int numberOfPieces, int wage) {

        super(firstName, lastName);
        setNumberOfPieces(numberOfPieces);
        setWage(wage);
        
    }

//       setters
    private void setNumberOfPieces(int numberOfPieces) {
        if (numberOfPieces < 0) {
            numberOfPieces = 0;
        }
        this.numberOfPieces = numberOfPieces;
    }

    private void setWage(int wage) {
        if (wage < 0) {
            wage = 0;
        }
        this.wage = wage;
    }

//       getterrs
    public int getNumberOfPieces() {
        return numberOfPieces;
    }

    public int getWage() {
        return wage;
    }

//       methods:
    public int getPay() {
        return numberOfPieces * wage;
    }
    
    @Override
    public void display() {
        System.out.println (lastName + ", " + firstName + " is a piece worker with pay of  " + getPay()+"$");
    }
    
}
