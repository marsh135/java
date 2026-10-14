
public class overflow {
    public static void main(String[] args)
    {
        int max =  Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        double maxi = Double.MAX_VALUE;
        double mini = Double.MIN_VALUE;
        double overflow = maxi+1;
        double underflow = mini-1;

        System.out.println("Max Value: " + max);
        System.out.println("Min Value: " + min);
        System.out.println("Overflow Value: " + overflow);
        System.out.println("Underflow Value: " + underflow);
        System.out.println("Max Double Value: " + maxi);
        System.out.println("Min Double Value: " + mini);
   }
}
