public class CountSpecial {
    public static void main(String[] args) {
        String s = "Hello $ @ ! * & ";
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) { 
            char ch = s.charAt(i);
            
            if ((ch >= 32 && ch <= 47) || 
                (ch >= 58 && ch <= 64) || 
                (ch >= 91 && ch <= 96) || 
                (ch >= 123 && ch <= 126)) {
                count++;
            }
        }

        System.out.println("No. of Special Characters are: " + count);
    }
}

