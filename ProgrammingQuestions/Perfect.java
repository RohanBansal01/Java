public class Perfect{
    public static void Perfect(int n){
        int sum=0;
    for(int i=1;i<=n;i++){
        if(n%i==0){
            
            sum=sum+i;
        }
        

    }
    if(sum%n==0){
        System.out.println("It is a Perfect no.");

    }
    else{
        System.out.println("Not a Perfect no.");
    }
}
public static void main(String[] args){
    Perfect(6);
}
}
