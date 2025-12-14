import java.util.*;

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                char c = (char)(((ch - 'A' + shift) % 26) + 'A');
                result.append(c);
            }
            else if (Character.isLowerCase(ch)) {
                char c = (char)(((ch - 'a' + shift) % 26) + 'a');
                result.append(c);
            }
            else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose : 1 for encrypt, 2 for decrypt:");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        System.out.print("Enter shift value: ");
        int shift = scanner.nextInt();

        switch (choice) {

            case 1:
                String encrypted = encrypt(text, shift);
                System.out.println("Encrypted text : " + encrypted);
                break;

            case 2:
                String decrypted = decrypt(text, shift);
                System.out.println("Decrypted text : " + decrypted);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
