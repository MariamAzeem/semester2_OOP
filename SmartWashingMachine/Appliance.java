public abstract class Appliance { //abstract class 
    protected String brand;
    protected String model;

    public Appliance(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public abstract void start(); //abstract mathod overriden in WashingMachine
}