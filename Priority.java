class PriorityThread extends Thread{
    public PriorityThread(String name){
        super(name);
    }
    @Override 
    public  void run(){
      for(int i=0;i<3;i++){
        String s="";
        for(int j=0;j<10;j++){
          s+="a";
          System.out.println(Thread.currentThread().getName() + " -> "+ Thread.currentThread().getPriority() + " j --> " +i);
        }
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    }
   
}

public class Priority {
    public static void main(String[] args) throws InterruptedException{
        PriorityThread l=new PriorityThread("Low");
        PriorityThread M=new PriorityThread("Medium");
        PriorityThread H=new PriorityThread("High");
        l.setPriority(Thread.MIN_PRIORITY);
        M.setPriority(Thread.NORM_PRIORITY);
        H.setPriority(Thread.MAX_PRIORITY);
        l.start();
        // l.join();
        M.start();
        H.start();
    }
}
