class EvenThread extends EvenThread{
    public void run(){
        try{
            for(int i=2;i<=10;i+=2){
                System.out.println("Even : "+i);
                Thread.sleep(200);
            }
        }
        catch (Exception e){ }
    }
}
class OddThread extends Thread{
    public void run(){
        try{
            for(int i=1;i<=9;i+=2){
                System.out.println("Odd : "+i);
                Thread.sleep(200);
            }
        }
        catch (Exception e){ }
    }
}
public class OddEvenThread{
    public static void main(String[] args){
        new OddThread().start();
        new EvenThread().start();
    }
}