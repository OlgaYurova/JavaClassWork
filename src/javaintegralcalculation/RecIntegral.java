package javaintegralcalculation;

public class RecIntegral {
    
    private static final double MIN_VALUE = 0.000001;
    private static final double MAX_VALUE = 1000000.0;
    
    private double upperLim;
    private double lowLim;
    private double step;
    private double result;
    
    public RecIntegral(double lowLim, double upperLim, double step) throws InvalidRangeException{
        
        validateRange(lowLim);
        validateRange(upperLim);
        validateRange(step);
        
        this.lowLim = lowLim;
        this.upperLim = upperLim;
        this.step = step;
        this.result = 0.0;
    }
    
    public RecIntegral(double lowLim, double upperLim, double step, double result) throws InvalidRangeException{
        
        validateRange(lowLim);
        validateRange(upperLim);
        validateRange(step);
        
        this.lowLim = lowLim;
        this.upperLim = upperLim;
        this.step = step;
        this.result = result;
    }
    
    public double getLowLim(){return lowLim;}    
    public double getUpperLim(){return upperLim;}    
    public double getStep(){return step;}    
    public double getResult(){return result;}    
    
    public void setLowLim(double lowLim){
        this.lowLim = lowLim;
    }
    public void setUpperLim(double upperLim){
        this.upperLim = upperLim;
    }
    public void setStep(double step){
        this.step = step;
    }
    public void setResult(double result){
        this.result = result;
    }
    
    public double CalcIntegral(double lowLim, double upLim, double step){
        
        double start, h, sumS = 0;
        
        start = lowLim;
        
        do{
            h = Math.min(step, (upLim - start));
            sumS += h * (Math.cos(start) + Math.cos(start + h))/2;
            start += h;
        }while((start) < upLim);
          
        return sumS;   
    }
    
        private void validateRange(double value) throws InvalidRangeException {
        if (value < MIN_VALUE || value > MAX_VALUE) {
            throw new InvalidRangeException(
                "The data value must be in the range from " + 
                MIN_VALUE + " to " + MAX_VALUE + "\n", value
            );
        }
    }
}
