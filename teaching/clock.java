
import java.util.concurrent.TimeUnit;

public class clock {
    public static void main(String[] args){
        int counter = 0;
        for(int hour= 0; hour <24; hour++){
            for(int minute = 0; minute <60; minute++)
            {
                for(int second = 0; second<60; second++)
                    {
                        try{
                            TimeUnit.SECONDS.sleep(1);
                        }
                        catch(InterruptedException e){
                            e.printStackTrace();
                        }
                        System.out.print(hour+":");
                        if(minute < 10)
                            System.out.print("0" + minute +":");
                        else
                            System.out.print(minute+":");
                        if(second < 10)
                            System.out.println("0" + second);
                        else
                            System.out.println(second);
                        counter++;
}
            }
        System.out.println(counter);
        }
    }
}




