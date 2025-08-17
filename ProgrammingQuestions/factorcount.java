public class factorcount{
    public static void factorcount(int n){
        int count = 1;

    for(int i=1;i<=n/2;i++){
        if(n%i==0){
            count++;
        }
    
        

    }

    System.out.println(count);
}
public static void main(String[] args){
    factorcount(2);
}
}