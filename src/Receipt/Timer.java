package Receipt;
import java.util.TimerTask;

import Options.Menu;
public class Timer extends Receipt {
	public static void main(String[] args) {
        Timer timer = new Timer();
        timer.Receipt(new TimerTask() {
            @Override
            public void run() {
                // Change to another class here
                Menu.main(new String[0]);
            }
        }, 10000); // Change to another class after 5 seconds (5000 milliseconds)
    }

	private void Receipt(TimerTask timerTask, int i) {
		// TODO Auto-generated method stub
		
		
	}

}
