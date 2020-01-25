/**
 *   Simple program to take an message as input from the user and encrypt/decrypt it by using a ceasar cipher,
 *   offsetting the characters by a certain amount, as also provided by the user.
 *
 *   @author Callum Inglis
 *   @date 2020-01-25
 *   @subject CS207 - Lab 0
 */

import java.util.Scanner; // Reading user input

public class CeasarCipher {

    final String message; // The message to be encrypted/decrypted, as entered by the user

    CeasarCipher() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your coded message: "); // Prompt user for message
        this.message = input.nextLine();
    }

    /**
     * Prompt user for the number of characters for which the string is to be shifted
     * @return number of characters to shift by
     */
    private int shiftValue() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a shift value: "); // Prompt user for shift value

        return input.nextInt();
    }

    /**
     *  Cracks the Ceaser cipher and displays input and result to the user
     */
    private void crack() {
        StringBuilder decoded = new StringBuilder(); // End result of decoded string

        int shift = shiftValue();

        for (int i = 0; i < message.length(); i++) { // For each letter
            char temp = message.charAt(i);
            if (temp != ' ') // Only shift valid chars
                temp -= shift;

            decoded.append(temp);
        }

        System.out.println("\"" + message + "\" has been translated to mean \"" + decoded + "\"");
    }

    public static void main(String[] args) {
        CeasarCipher c = new CeasarCipher();
        c.crack();
    }
}
