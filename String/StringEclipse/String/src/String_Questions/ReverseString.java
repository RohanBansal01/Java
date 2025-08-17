package String_Questions;

public class ReverseString {
    public static void main(String[] args) {
        String s = "hello";
        char[] arr = s.toCharArray(); 
        int left = 0, right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        String reversedString = new String(arr); 
        System.out.println("Reversed String: " + reversedString);
    }
}


 