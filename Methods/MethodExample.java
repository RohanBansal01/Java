public class MethodExample{
    public static void m1(int a){
        System.out.println("WE are Inside m1");
        int c = a*2;
        System.out.println(c);
        

    }

    public static void main(String[] args) {
        System.out.println("We arre Starting Main");
        m1(4);
        System.out.println("We are Ending");
    }
    
}