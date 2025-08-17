public class Thread1 extends Thread{
    @Override
    public void run(){
        for(int i =1;i<1;i++){
            System.out.println("Thread1");
        }
    }
    class Thread2 extends Thread{
        @Override
        public void run(){
            for(int i =1;i<10;i++){
                System.out.println("Thread2");
            }
        }
    }
}