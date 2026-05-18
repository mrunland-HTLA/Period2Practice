import java.util.Timer;
import java.util.TimerTask;

public class RocketTimer {
Timer liftOff;
TimerTask liftOffTask;

    public RocketTimer() {
        liftOff = new Timer();
        liftOffTask = new TimerTask() {
        int count = 10;

            @Override
            public void run() {
                if (count > 0) {
                    System.out.println(count--);
                } else {
                    System.out.println("Liftoff");
                    liftOff.cancel();
                }
            }
        };
        liftOff.schedule(liftOffTask,0,1000);
    }
}
