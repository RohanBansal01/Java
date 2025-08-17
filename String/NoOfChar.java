public class NoOfChar {
        public static void main(String[] args) {
            String S1="Rohan1234@$%^";
            int count =0;
            for(int i =0;i<S1.length();i++){
                char c = S1.charAt(i);
                if (S1.charAt(i)<='Z' && S1.charAt(i)>='A'){
                    count++;
                    
                    
                }
                else if(S1.charAt(i)>=97 && S1.charAt(i)<=122){
                    count++;
    
                }

            }
            System.out.println("No. of characters in the String is "+count);
        }
}
        
    
