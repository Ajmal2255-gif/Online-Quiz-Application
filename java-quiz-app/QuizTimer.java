import java.util.Timer;
import java.util.TimerTask;

public class QuizTimer {
    private Timer timer;
    private int timeRemaining; // in seconds
    private boolean timeUp = false;
    
    public QuizTimer(int timeInMinutes) {
        this.timeRemaining = timeInMinutes * 60;
        this.timer = new Timer();
    }
    
    public void startTimer() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeRemaining > 0) {
                    timeRemaining--;
                    if (timeRemaining % 60 == 0) { // Display every minute
                        System.out.println("\n⏰ Time remaining: " + (timeRemaining / 60) + " minutes");
                    }
                } else {
                    timeUp = true;
                    System.out.println("\n⏰ TIME'S UP! Quiz will be submitted automatically.");
                    timer.cancel();
                }
            }
        }, 1000, 1000); // Start after 1 second, repeat every 1 second
    }
    
    public void stopTimer() {
        if (timer != null) {
            timer.cancel();
        }
    }
    
    public boolean isTimeUp() {
        return timeUp;
    }
    
    public int getTimeElapsed(int originalTime) {
        return (originalTime * 60) - timeRemaining;
    }
    
    public String getFormattedTimeRemaining() {
        int minutes = timeRemaining / 60;
        int seconds = timeRemaining % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
