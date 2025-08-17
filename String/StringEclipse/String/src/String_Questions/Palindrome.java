package String_Questions;

public class Palindrome {

	public static void main(String[] args) {
		 String s = "aba";
		 char [] arr = s.toCharArray();
		 int left = 0 , right = s.length()-1;
		 while(left<right) {
			 char temp = arr[left];
			 arr[left]=arr[right];
			 arr[right]=arr[left];
			 
			 left++;
			 right--;
		 }
		 String reverseString = new String(arr);
		 if(s.equals(reverseString)) {
			 System.out.println("Your String is Palindrome");
		 }
		 else {
			 System.out.println("Your String is Not Palindrom");
		 }
	}

}
