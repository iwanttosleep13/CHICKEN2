public class ChickenOrEgg {
    static boolean chickenTurn = true;
    static String last;

    static synchronized void say(String word, boolean chicken) throws InterruptedException {
        while (chickenTurn != chicken) {
            ChickenOrEgg.class.wait();
        }
        System.out.println(word);
        last = word;
        chickenTurn = !chickenTurn;
        ChickenOrEgg.class.notifyAll();
    }

    static class Speaker extends Thread {
        String word;
        boolean chicken;
        Speaker(String word, boolean chicken) {
            this.word = word;
            this.chicken = chicken;
        }
        public void run() {
            try {
                for (int i = 0; i < 10; i++) say(word, chicken);
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Speaker first = new Speaker("Курица", true);
        Speaker second = new Speaker("Яйцо", false);
        first.start();
        second.start();
        while (first.isAlive() || second.isAlive()) {
            Thread.sleep(5);
        }
        first.join();
        second.join();
        System.out.println("победил: " + last);
    }
}
