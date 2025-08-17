package String_Questions;

public class ReverseWord {
    public static void main(String[] args) {
        String input = "Hello World I am Rohan";
        String reversed = reverseEachWord(input);
        System.out.println(reversed);
    }

    public static String reverseEachWord(String str) {
        String result = "";
        String word = "";
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            if (ch != ' ') {
                word = ch + word;
            } else {
                result += word + " ";
                word = "";
            }
        }
        
        result += word;
        return result;
    }
}

