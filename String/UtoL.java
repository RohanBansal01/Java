

public class UtoL {
    public static void main(String[] args) {
        String S1="Hellomy NameisRohan";
        
        String S2 =" ";
        System.out.println(S1.charAt(0));
        for(int i =0;i<S1.length();i++){
            char c = S1.charAt(i);
            if (S1.charAt(i)<=90 && S1.charAt(i)>=65){
                c = (char)(c+32);
                S2=S2+c;
                
                
            }
            else if(S1.charAt(i)>=97 && S1.charAt(i)<=122){
                c = (char)(c-32);
                S2=S2+c;

            }
            else {
                S2=S2+c;
            }
        }
        System.out.println(S2);
    }
    
}
