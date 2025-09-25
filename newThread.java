class Methods extends Thread{
    @Override
    public void run(){
     for (int i = 0; i <=5; i++) {
         try {
             Thread.sleep(5000);
         } catch (Exception e) {
            throw new RuntimeException(e);
         }
         System.out.println(i+":-->"+i);
     }
    }
}
 
 
public class newThread {
     public static void main(String[] args) throws InterruptedException {
        Methods t1=new Methods();
        t1.start();
        t1.join();
        System.out.println("Hello");
     }
}
