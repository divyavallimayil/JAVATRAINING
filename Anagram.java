
import java.util.Scanner;
public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sentence 1: ");
        String s1 = sc.nextLine();
        System.out.print("Sentence 2: ");
        String s2 = sc.nextLine();
        s1 = s1.replace(" ", "").toLowerCase();
        s2 = s2.replace(" ", "").toLowerCase();
        boolean isAnagram = true;
        if (s1.length() != s2.length()) {
            isAnagram = false;
        }
        else {
            for (int i = 0; i < s1.length(); i++) {
                char ch = s1.charAt(i);
                int count1 = 0;
                int count2 = 0;
                for (int j = 0; j < s1.length(); j++) {
                    if (s1.charAt(j) == ch) {
                        count1++;
                    }
                    if (s2.charAt(j) == ch) {
                        count2++;
                    }
                }
                if (count1 != count2) {
                    isAnagram = false;
                    break;
                }
            }
        }
        if (isAnagram) {
            System.out.println("Anagrams");
        }
        else {
            System.out.println("Not Anagrams");
        }
        sc.close();
    }
}
