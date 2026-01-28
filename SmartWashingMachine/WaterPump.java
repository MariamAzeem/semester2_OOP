public class WaterPump {
    private Thread p;
    private boolean isPumped = false; //checks if water is filled before draining.

    public void pumpWater() { //pumps water
        if(isPumped){
            System.out.println("Water is already filled.");
        }
        else{
        p = new Thread(new PumpThread());
        p.start();  //pump thread
        isPumped = true;
        }
    }

    public void drainWater() { //drains water 
        if (isPumped) {
            System.out.println("Draining water...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Draining Inturrupted.");
            }
            System.out.println("Draining complete...");
            isPumped=false;
        }
        else{
            System.out.println("No water in machine.");
        }
    }
}
