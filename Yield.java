class newYield extends Thread{
    @Override
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println(Thread.currentThread().getName());
            Thread.yield();
        }
    }
}
public class Yield {
    public static void main(String[] args) {
        newYield y1=new newYield();
        newYield y2=new newYield();
        y1.start();
        y2.start();
    }
}
