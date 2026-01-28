public class User {
    private WashingMachine machine; //aggregation

    public User(WashingMachine machine) {
        this.machine = machine;
    }

    public void runMachine() { //user controls machine
        machine.panel.controls();
    }
}
