class Counter{
     private int count=0;
    //add synchronized  keyword to below method and you will achieve 2000 as output -> if not used leads to race condition
     public  void increment(){
        count++;
     }
     public int getCount(){
        return count;
     }
}

public class Sync extends Thread{
      private Counter counter;
      public Sync(Counter counter){
        this.counter=counter;
      }
      @Override
      public void run(){
        for(int i=0;i<1000;i++){
            counter.increment();
        
        }
      }

    public static void main(String[] args) {
        Counter counter=new Counter();
        Sync s1=new Sync(counter);
        Sync s2=new Sync(counter);
        s1.start();
        s2.start();
        try {
            s1.join();
            s2.join();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println(counter.getCount());

    }
}
