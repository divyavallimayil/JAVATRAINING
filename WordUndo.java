import java.util.Scanner;
public class WordUndo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();
        int i;
        for (i = str.length() - 1; i >= 0; i--) {
            if (str.charAt(i) == ' ') {
                break;
            }
        }
        if (i == -1) {
            System.out.println("Empty sentence");
        }
        else {
            System.out.println(str.substring(0, i));
        }
        sc.close();
    }
}
