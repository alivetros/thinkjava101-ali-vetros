import java.util.Scanner;

public class WordTools {

    public static String reverse(String s) {
        String r = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            r += s.charAt(i);
        }
        return r;
    }

    public static int countLetter(String s, char target) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String s) {
        return s.equals(reverse(s));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a word (3+ letters): ");
        String word = in.next();

        System.out.println("Reversed: " + reverse(word));
        System.out.println("First letter: " + word.charAt(0));
        System.out.println("Last letter: " + word.charAt(word.length() - 1));
        System.out.println("Number of a's: " + countLetter(word, 'a'));
        System.out.println("First a is at index " + word.indexOf('a'));
        System.out.println("First three letters: " + word.substring(0, 3));
        System.out.println("Palindrome? " + isPalindrome(word));
    }
}
