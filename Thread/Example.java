
public class Example {
    public static void main(String[] args) throws InterruptedException {
        
    
    Count c = new Count();
   Thread t1 = new Thread(() -> {
    synchronized(c) {
    for(int i = 0; i<1000;i++)
     c.count();}
}); 

Thread t2 = new Thread(() -> {
    synchronized(c){     
    for(int i = 0; i<1000;i++)
    c.count();}
}); 
t1.start();
t2.start();
t1.join();
t2.join();
c.getCount();
}
}

