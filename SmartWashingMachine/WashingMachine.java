import java.io.FileWriter;
//import java.io.IOException;
public class WashingMachine extends Appliance {
    private Motor motor; // Motor used in the washing machine
    private WaterPump pump; // Water pump to fill or drain water
    private WashMode mode = new NormalWash(); // Default washing mode
    private int washTime = 3000; // Default wash time in milliseconds
    public ControlPanel panel; // Control panel to interact

    public WashingMachine(String brand, String model, Motor motor, WaterPump pump, ControlPanel panel) {
        super(brand, model);
        this.motor = motor;
        this.pump = pump;
        panel.machine = this;
        this.panel = panel;
    }

    public void setMode(WashMode mode) {
        this.mode = mode;
    }

    public void settime(int washTime) {
        this.washTime = washTime;
    }

    // public mathod overriden from Appliance to call private
    // mathods(washing(),rinsing(),drying())
    public void start() {
        try {
            FileWriter writer = new FileWriter("WM.txt",true);
            writer.write("Machine started\n");
            writer.close();
        } catch (Exception e) {
        }
        System.out.println("Washing Machine Starting...");
        mode.activate();
        washing(washTime);
        rinsing();
        drying();
        System.out.println("All the cycles are completed.");
        try {
            FileWriter writer = new FileWriter("WM.txt",true);
            writer.write("Machine stopped\n");
            writer.close();
        } catch (Exception e) {
        }
    }

    // washing using all 4 threads and drain water in end
    private void washing(int time) {
        System.out.println("Washing started...");
        motor.rotate(); // start motor
        pump.pumpWater(); // fill water
        Thread timer = new Thread(new TimerThread(time));
        timer.start(); // start timer
        Thread mixing = new Thread(new DetergentThread());
        mixing.start(); // mix detergent
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            System.out.println("Washing Inturrupted.");
        }
        motor.stop(); // stops motor after washtime
        System.out.println("Washing completed.");
        pump.drainWater(); // water drained
    }

    // rinsing using 3 threads and draining water in end
    private void rinsing() {
        System.out.println("Rinsing started...");
        motor.rotate(); // motor starts for rinsing
        pump.pumpWater(); // fill water again
        Thread timer = new Thread(new TimerThread(3000));
        timer.start(); // start timer
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println("Washing Inturrupted.");
        }
        motor.stop(); // motor stopped after rinsing
        System.out.println("Rinsing completed.");
        pump.drainWater(); // water drained
    }

    // drying using 2 threads only
    private void drying() {
        System.out.println("Drying started...");
        motor.rotate(); // motor starts for drying
        Thread timer = new Thread(new TimerThread(3000));
        timer.start(); // start timer
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println("Washing Inturrupted.");
        }
        motor.stop(); // motor stopped after drying
        System.out.println("Drying completed.");
    }
}