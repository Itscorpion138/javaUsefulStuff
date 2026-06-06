package com.mycompany.unihomeworks;


/**
 *
 * @author Itscorpion
 */


public class UIControl {
//    fields
  private  boolean IsEnabled = true;
//    constructor
    public UIControl(boolean isEnabled) {
       this.IsEnabled = isEnabled;
        System.out.println("UIControl");
    }
  
  
  public void enable(){
      IsEnabled = true;
  }
  public void disable(){
      IsEnabled = false;
  }
  
  public boolean getIsEnabled(){
      return IsEnabled;
  }
  
  
  
  
}
