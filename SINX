public class ChickenOrEgg {

    static String lastSpeaker = null;
    static final int ROUNDS = 10;

    static boolean chickenTurn = true;

    static synchronized void say(String word, boolean isChicken)
            throws InterruptedException {

        // ждём своей очереди
        while (chickenTurn != isChicken) {
            ChickenOrEgg.class.wait();
        }

        System.out.println(word);
        lastSpeaker = word;

        // передаём ход другому потоку
        chickenTurn = !chickenTurn;

        ChickenOrEgg.class.notifyAll();
    }

    public static void main(String[] args) throws InterruptedException {

        Thread chicken = new Thread(() -> {
            try {
                for (int i = 0; i < ROUNDS; i++) {
                    say("Курица", true);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread egg = new Thread(() -> {
            try {
                for (int i = 0; i < ROUNDS; i++) {
                    say("Яйцо", false);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        chicken.start();
        egg.start();

        chicken.join();
        egg.join();

        System.out.println("Спор окончен. Победила " + lastSpeaker);
    }
}
