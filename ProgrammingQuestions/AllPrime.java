public class AllPrime{
    public static void prime(int n){
        int count = 1;

    for(int i=2;i<=n;i++){
        boolean isPrime = true;
        for (int j=2;j<=i/2;j++){
            if(i%j==0){
                isPrime=false;
            }
 
            

        }
        if (isPrime==true) {
            System.out.print(i+" ");
            
        }
      
    

    }

}
public static void main(String[] args){
    prime(23);
}
}