public class raceCondition
{
    public static void main(String[] args) throws InterruptedException
    {
        InventoryCounter InventoryCounter = new InventoryCounter();
        IncrementingThread incrementingthread = new IncrementingThread(InventoryCounter);
        DecrementingThread decrementingthread = new DecrementingThread(InventoryCounter);

        incrementingthread.start();
        System.out.println("Incrementing thread is started : " + incrementingthread.getName());
        System.out.println("Incrementing thread priority is : " + incrementingthread.getPriority());
        incrementingthread.join();

        decrementingthread.start();
        System.out.println("Decrementing thread is started : " + decrementingthread.getName());
        System.out.println("Decrementing thread priority is : " + decrementingthread.getPriority());
        decrementingthread.join();

        System.out.println("Final count of items is : " + InventoryCounter.getItems());
    }
    
    public static class IncrementingThread extends Thread{

        private InventoryCounter inventoryCounter;

        public IncrementingThread(InventoryCounter inventoryCounter)
        {
            this.inventoryCounter = inventoryCounter;
        }

        // here run() method is automatically overridden
        // without even writing @override manually
        // this is default behaviour of java
        public void run()
        {
            for(int i=0;i<=1000;i++)
            {
                inventoryCounter.addItems();
            }
        }
    }

    public static class DecrementingThread extends Thread{

        private InventoryCounter inventoryCounter;

        public DecrementingThread(InventoryCounter inventoryCounter)
        {
            this.inventoryCounter = inventoryCounter;
        }

        // here run() method is automatically overridden
        public void run()
        {
            for(int i=0;i<=899;i++)
            {
                inventoryCounter.removeItems();
            }
        }
    }

    private static class InventoryCounter
    {
        private int items =0;

        public void addItems()
        {
            items ++;
        }

        public void removeItems()
        {
            items --;
        }

        public int getItems()
        {
            return items;
        }
    }
}