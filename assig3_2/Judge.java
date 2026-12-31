//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178

public class Judge implements Runnable {
    private final GamePlay game;

    public Judge(GamePlay game) {
        this.game = game;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                game.makeCoinAvail(false);
                Thread.sleep(1000);
                game.makeCoinAvail(true);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
