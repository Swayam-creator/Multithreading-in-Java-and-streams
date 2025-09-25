class myThread extends Thread{
    @Override
    public void run(){
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println("Handle exception");
        }
    }
}

public class Interrupt {
    public static void main(String[] args) {
        myThread m1=new myThread();
        m1.start();
        m1.interrupt();
       // interrupting the current thread's execution
    }
}
