public class Motor {
    private Thread m;
    public void rotate() {     
        m = new Thread(new MotorThread());     
        m.start(); //motor thread
    }
    public void stop(){ //stops motor after wash time
        m.interrupt();
        try{
            m.join();
        } catch(InterruptedException e){}
    }
}
