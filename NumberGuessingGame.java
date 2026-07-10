import java.util.*;

class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        char ch;

        do {
            int num = random.nextInt(100) + 1;   // Changed: Generates a new number (1-100) for every new game

            int guess;

            do {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess == num) {
                    System.out.println("Congratulations! You won the game.");
                } else if (guess < num) {
                    System.out.println("Your guess is lower than the number.");
                } else {
                    System.out.println("Your guess is higher than the number.");
                }

            } while (guess != num);   // Changed: Keep asking until the correct guess

            System.out.print("Do you want to play again? (y/n): ");
            ch = Character.toLowerCase(sc.next().charAt(0));

        } while (ch == 'y');

        sc.close();
    }
}
