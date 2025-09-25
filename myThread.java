class World implements Runnable{
    @Override
    public void run(){
        System.out.println("Thread is running");
        System.out.println("Hello World");
    }
}
class Hello extends Thread{
    @Override
    public void run(){
        System.out.println("Hello from Thread class");
    }
}
public class myThread{
    public static void main(String[] args) throws  InterruptedException {
        Thread t1=new Thread(new World());
        Thread t2=new Thread(new World());
        System.out.println(Thread.currentThread().getName());
        t1.start();
        t2.sleep(5000);
    //     System.out.println(Thread.currentThread().getName());
    //     Hello h1=new Hello();
    //     h1.start();
    //     System.out.println(Thread.currentThread().getName());
    // }
}
}