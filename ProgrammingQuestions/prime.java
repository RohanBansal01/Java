public class prime{
    public static void prime(int n){
        int count = 1;

    for(int i=1;i<=n/2;i++){
        if(n%i==0){
            count++;
        }
    
        

    }
    if(count>=2){
        System.out.println("It is a primeno.");
    }
    else{
        System.out.println("Not a prime");
    }
    System.out.println(count);
}
public static void main(String[] args){
    prime(6);
}
}