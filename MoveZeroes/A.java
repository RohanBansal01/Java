public class A {
    public static void main(String[] args) {
        System.out.println(new A());
        System.out.println(new A());
        System.out.println(new A());

        A a1 = new A();
        A a2 = new A();
        A a3 = new A();

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
        System.gc();
    }
    
}
