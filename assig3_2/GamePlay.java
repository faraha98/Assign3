//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178

import java.util.Random;

public class GamePlay {
    private boolean coin_available_ = true;
    private int rounds_counter_ = 0;
    private final Random random = new Random();

    public synchronized void makeCoinAvail(boolean val) {
        this.coin_available_ = val;
        if (val) {
            notifyAll();
        }
    }

    public synchronized int flipCoin() {
        while (!coin_available_) {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting for coin");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return 0;
            }
        }

        System.out.println(Thread.currentThread().getName() + " is flipping coin");
        coin_available_ = false;
        rounds_counter_++;
        int result = random.nextInt(2); // 0 = false/fail, 1 = true/success
        coin_available_ = true;
        notifyAll();
        return result;
    }

    public synchronized int getNumOfRounds() {
        return rounds_counter_;
    }
}
