
import java.util.concurrent.TimeUnit;

public class Countdown {
    public static void main(String[] args) throws InterruptedException {
        int minutes = 10;

        for (int remaining = minutes * 60; remaining >= 0; remaining--) {
            System.out.printf("%02d:%02d%n", remaining / 60, remaining % 60);

            if (remaining > 0) {
                TimeUnit.SECONDS.sleep(1);
            }
        }
    }
}
