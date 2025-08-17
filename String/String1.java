public class String1{
    public static void main(String[] args) {

        String S3 = "Hello";
        String S4 = "Hello";

        System.out.println(S3.equals(S4));
        System.out.println(S3==S4);
        
        String S1= new String("hello");
        String S2 = new String("hello");
        System.out.println(S1.equals(S2));
        System.out.println(S1==S2);
    }
}