package String_Questions;

public class Anagram {
	public static void main(String[] args) {
		String s1="silent";
		String s2 = "Listen";
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		
		char[] c1 = s1.toCharArray();
		int n=c1.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (c1[j] > c1[j + 1]) {
                    char temp = c1[j];
                    c1[j] = c1[j + 1];
                    c1[j + 1] = temp;
                }
            }
        }
        char[] c2= s2.toCharArray();
        
        int n2 =c2.length;
        for (int i = 0; i < n2 - 1; i++) {
            for (int j = 0; j < n2 - i - 1; j++) {
                if (c2[j] > c2[j + 1]) {
                    char temp =c2[j];
                    c2[j] = c2[j + 1];
                    c2[j + 1] = temp;
                }
            }
        }
        
        String s3 = new String(c1);
        String s4= new String(c2);
        
        if(s3.equals(s4)) {
        	System.out.println("This is Anagram");
        }
        else {
        	System.out.println("This is not Anagram");
        }
		
	}

}
