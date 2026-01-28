import java.util.ArrayList;
class EvenThread extends Thread{
    ArrayList <Integer> evenNum = new ArrayList<>();
    public void run(){
        try{
            for(int i = 1001; i < 2000; i++){
                if(i%2==0){
                    evenNum.add(i);
                }
            }
        }
        catch(Exception e){
            System.out.println("Error in even thread: " + e.getMessage());
        }
    }
    public ArrayList <Integer> getEvenNum(){
        return evenNum;
    }
}
class OddThread extends Thread{
    ArrayList <Integer> oddNum = new ArrayList<>();
    public void run(){
        try{
            for(int i = 1001; i < 2000; i++){
                if(i%2!=0){
                    oddNum.add(i);
                }
            }
        }
        catch(Exception e){
            System.out.println("Error in odd thread: " + e.getMessage());
        }
    }
    public ArrayList <Integer> getOddNum(){
        return oddNum;
    }
}
public class Threads{
    public static void main(String[] args) {
        EvenThread evenThread = new EvenThread();
        OddThread oddThread = new OddThread();
        evenThread.start();
        oddThread.start();
        try{
            evenThread.join();
            oddThread.join();
        }
        catch(InterruptedException e){
            System.out.println("Traed interrupted " + e.getMessage());
        }
        System.out.println("Odd Numbers");
        System.out.println(oddThread.getOddNum());
        System.out.println("Even Numbers");
        System.out.println(evenThread.getEvenNum());
    }
}
