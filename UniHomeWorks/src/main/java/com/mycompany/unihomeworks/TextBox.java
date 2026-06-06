package com.mycompany.unihomeworks;


/**
 *
 * @author Itscorpion
 */

public class TextBox extends UIControl {
//    field (attrebiute)
    private String text;
    
//    costructor:
    public TextBox(String text){
        super(true);
        this.text = text;
    }  
    
//    overload constructor
    public TextBox(){
        super(true);
        this.text = "";
        System.out.println("TextBox");
    }
   
//    setter:
    public void setText(String txt){
        text = txt;
    }

//      getter:
   public String getText(){
       return text;
   }

//    method
   public void clearText(){
       text = "";
   }   
   @Override
    public String toString(){
        return "text = " + text;
    }
       
}
