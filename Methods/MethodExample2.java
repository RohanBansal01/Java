public class MethodExample2{
    public static void m1(int a){
        System.out.println("WE are Inside m1");
        int c = a*2;
        System.out.println(c);
        

    }
    public static void m2(boolean a){
        System.out.println("WE are Inside m2");
        boolean c = !(a);
        System.out.println(c);
        

    }
    public static void m3(double a){
        System.out.println("WE are Inside 3");
        double c = a*2;
        System.out.println(c);
        

    }
    public static void m4(short a){
        System.out.println("WE are Inside m4");
        short c = (a);
        System.out.println(c);
        

    }
    public static void m5(char b){
        System.out.println("WE are Inside m5");
        char c = ++b;
        System.out.println(c);
        

    }
    public static void m6(byte a){
        System.out.println("WE are Inside m6");
        byte c = a;
        System.out.println(c);
        

    }    public static void m7(float a){
        System.out.println("WE are Inside m1");
        float c = a/2;
        System.out.println(c);
        

    }
    public static void m8(long a){
        System.out.println("WE are Inside m1");
        long c = a/2;
        System.out.println(c);
        

    }
    public static void m9(String a){
        System.out.println("WE are Inside m1");
        String c = a+2;
        System.out.println(c);
        

    }

    public static void main(String[] args) {
        System.out.println("We arre Starting Main");
        m1(4);
        m2(true);
        m3(22);
        
        m5('A');
       

        System.out.println("We are Ending");
    }
    
}
