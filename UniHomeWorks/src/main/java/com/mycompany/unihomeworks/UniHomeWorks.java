package com.mycompany.unihomeworks;

/**
 *
 * @author Itscorpion
 */
public class UniHomeWorks {

    public static void main(String[] args) {
//       public means available everywhere
//       private means not available from any other place
//       protected means public in the same package but private for the other packages. if a package inherites from this, it would have access.
//       the default access modifier is package-private which only is public if accessed in the same package.
//        println by default uses toString() method of a class!!

        Worker hourlyWorker1 = new HourlyWorker("Erfan", "Modirian", 20, 15);
        Worker pieceWorker1 = new PieceWorker("Erfann", "Modiriann", 30, 20);
        hourlyWorker1.display();
        pieceWorker1.display();

    }

}
