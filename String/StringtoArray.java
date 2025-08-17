
public class StringtoArray {
    public static void main(String[] args) {
        String s = "Rohan";
        String [] arr = new String[s.length()];
 
        for(int i =0; i<s.length();i++){
            char c = s.charAt(i);
            arr[i] = "" +c;
        }
        System.out.println("String To Array is ");
        for (String ch : arr) {`
            System.out.print(ch + " ");
        }
        char[] c1 = s.toCharArray();
        System.out.println("Using Inbuilt Function");
        System.out.println(System.identityHashCode(arr[0]));
    }
    
}
