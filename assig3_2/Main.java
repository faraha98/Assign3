//Toqa abu amar , 215611385
//Farah Alhwagrh , 215348178

public class Main {
    public static void main(String[] args) {
        GamePlay game = new GamePlay();

        Gamer player1 = new Gamer(game);
        Gamer player2 = new Gamer(game);

        Thread t1 = new Thread(player1);
        Thread t2 = new Thread(player2);
        Thread judgeThread = new Thread(new Judge(game));

        t1.start();
        t2.start();
        judgeThread.start();

        try {
            t1.join();
            t2.join();
            judgeThread.interrupt();
            judgeThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (player1.getScore() > player2.getScore()) {
            System.out.println("player 1 wins");
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("player 2 wins");
        } else {
            System.out.println("tie");
        }
    }
}
