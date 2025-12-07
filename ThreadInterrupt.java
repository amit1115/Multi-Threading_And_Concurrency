public class ThreadInterrupt {
    public static void main(String[] args) {
        Thread thread = new Thread(new blockingTask());

        thread.start();

        thread.interrupt();
    }

    public static class blockingTask implements Runnable
    {
        @Override
        public void run()
        {
            try {
                Thread.sleep(500000);
            } catch (InterruptedException e) {
                System.out.println("Exiting blocking thread");
            }
        }
    }
}
