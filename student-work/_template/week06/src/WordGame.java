import java.util.Scanner;

public class WordGame {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int rounds = 0;
        System.out.print("Play? (yes/no) ");
        String answer = in.nextLine();

        while (answer.equals("yes")) {
            rounds++;
            System.out.println("Round " + rounds + " complete.");
            System.out.print("Play again? (yes/no) ");
            answer = in.nextLine();
        }

        System.out.println("You played " + rounds + " round(s).");

        System.out.print("First name: ");
        String name1 = in.nextLine();
        System.out.print("Second name: ");
        String name2 = in.nextLine();

        int diff = name1.compareTo(name2);
        if (diff < 0) {
            System.out.println(name1 + " comes before " + name2);
        } else if (diff > 0) {
            System.out.println(name2 + " comes before " + name1);
        } else {
            System.out.println("The names are the same.");
        }

        int hour = 7;
        int minute = 5;
        String time = String.format("%02d:%02d", hour, minute);
        System.out.println("Time: " + time);
    }
}
