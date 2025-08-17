public class NoOfVowels {
    public static void main(String[] args) {
        String s = "Hey My Name is Rohan a e i o u";
        int count =0;

        for(int i =0; i<s.length() ; i++){
            char ch =s.charAt(i);
            if ( ch == 97 ||
                 ch == 101 ||
                 ch == 105||
                 ch == 111||
                 ch == 117||
                 ch == 65 ||
                 ch == 69 ||
                 ch == 73 ||
                 ch == 79 ||
                 ch == 85){
                    count ++;

                 }
        }
        System.out.println("No. of vowels in String are : " + count);

    }
    
}
