package Projects;
import java.util.Scanner;

public class Calc {
    private double num1;
    private double num2;
    private String operation;
    private double result;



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
