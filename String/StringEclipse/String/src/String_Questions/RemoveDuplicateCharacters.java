package String_Questions;

public class RemoveDuplicateCharacters {
    public static String removeDuplicates(String str) {
        String result = "";
        
        for(int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            
            if(result.indexOf(currentChar) == -1) { 
                result = result + currentChar;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("This is the input String");
        String input = "Hello Woorld";
        String output = removeDuplicates(input);
        System.out.println("Output: " + output); 
    }
}

