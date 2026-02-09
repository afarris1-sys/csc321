import java.util.Scanner;

public class afarris4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Famous quote selection ===");
        System.out.println("1. Motivation");
        System.out.println("2. Humor");
        System.out.println("3. Wisdom");
        System.out.println("4. Kindnes");
        System.out.print("Enter your choice (1-4): ");

        int choice = input.nextInt();

        switch(choice) {
            case 1:
                System.out.println("Do the best you can until you know better. Then when you know better, do better.  Maya Angelou");
                break;
            case 2:
                System.out.println("A day without laughter is a day wasted. charlie chaplin");
                break;
            case 3:
                System.out.println("The fool doth think he is wise, but the wise man knows himself to be a fool.  William Shakespeare");
                break;
            case 4:
                System.out.println("What wisdom can you find that is greater than kindness? Jean-Jacques Rousseau");
                break;
            default:
                System.out.println("the choices say 1-4, please use read the instuctions again.");
        }

        input.close();
    }
}

