public class CeasarCipher {

    String message;

    CeasarCipher(String message) {
        this.message = message;
    }

    /*
        Cracks the Ceaser cipher
     */
    private void crack() {
        char temp;
        String decoded = "";

        for (int i = 0; i < message.length(); i++) {
            temp = message.charAt(i);
            if (temp != ' ')
                temp -= 3;

            decoded += temp;
        }

        System.out.println("\"" + message + "\" has been decoded to mean \"" + decoded + "\"");
    }

    public static void main(String[] args) {
        CeasarCipher c = new CeasarCipher("L DP D FRGHEUHDHU");
        c.crack();
    }
}
