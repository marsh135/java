package calculators;

public class Calc {
    /**
     * 
     * @param x - first number
     * @param y - second number
     * @return - value of x + y as a double
     */
    public double adder(double x, double y){
        return x+y;
    }
    public double subtractor(double x, double y){
        return x-y;
    }
    public double mutiplier(double x, double y){
        return x*y;
    }
    public double divider(double x, double y){
        return x/y;
    }
    public double rooter(double x){
        return Math.sqrt(x);
    }
    public double exponent(double x, double y){
        return Math.pow(x,y);
    }
}
