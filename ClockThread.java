import java.time.LocalTime;
public class ClockThread extends Thread {
    
    @Override
    public void run() {
        while (true) {
            LocalTime currentTime = LocalTime.now();
            System.out.println("Current time: " + currentTime);
            try {
                Thread.sleep(1000); // Update every second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break; // Exit the loop if interrupted
            }
        }
    }
}
