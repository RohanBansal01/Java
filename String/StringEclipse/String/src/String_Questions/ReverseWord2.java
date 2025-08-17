package String_Questions;

public class ReverseWord2 {
	    public static void main(String[] args) {
	        String input = "Hello World I am Rohan";
	        String reversed = reverseEachWord(input);
	        System.out.println(reversed);
	    }

	    public static String reverseEachWord(String str) {
	        String[] words = str.split(" "); 
	        String result = "";
	        
	        for (int i = 0; i < words.length; i++) {
	            result += reverseWord(words[i]);
	            if (i < words.length - 1) {
	                result += " "; 
	            }
	        }
	        
	        return result;
	    }

	    public static String reverseWord(String word) {
	        char[] chars = word.toCharArray();
	        int left = 0, right = chars.length - 1;
	        
	        while (left < right) {
	            char temp = chars[left];
	            chars[left] = chars[right];
	            chars[right] = temp;
	            left++;
	            right--;
	        }
	        
	        return new String(chars);
	    }
	}
