public class PumpThread implements Runnable {
    public void run() {
        System.out.println("Pump is pumping water...");
        try {
            Thread.sleep(1000); //simulate pumping
            System.out.println("Water is pumped.");
        } catch (InterruptedException e) {
            System.out.println("Pump interrupted.");
        }
    }
}