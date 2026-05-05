package javaintegralcalculation;

public class InvalidRangeException extends Exception{
    double errVal;
    
    public InvalidRangeException(String message) {
            super(message);
        }
    
    public double getErrVal(){ 
        return errVal; 
    }
        
    public InvalidRangeException(String message, double num) {
            super(message);
            errVal = num;
        }
}
