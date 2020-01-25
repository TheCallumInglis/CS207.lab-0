import java.util.Scanner;

public class CeasarCipher {

    String message;

    CeasarCipher() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your coded message: ");
        this.message = input.nextLine();
    }

    /*
        Cracks the Ceaser cipher
     */
    private void crack() {
        String decoded = "";

        Scanner input = new Scanner(System.in);
        System.out.println("Enter a shift value: ");
        int shift = input.nextInt();

        for (int i = 0; i < message.length(); i++) {
            char temp = message.charAt(i);
            if (temp != ' ')
                temp -= shift;

            decoded += temp;
        }

        System.out.println("\"" + message + "\" has been translated to mean \"" + decoded + "\"");
    }

    public static void main(String[] args) {
        CeasarCipher c = new CeasarCipher();
        c.crack();
    }
}
