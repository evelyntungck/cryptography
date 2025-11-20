public class caesarcipher
{
    public static String encode (String plainText, int key) {
        String encoded = "";
        for (int i = 0; i < plainText.length(); i++) {
            char currentChar = plainText.charAt (i);
            char base = 0;
            if (Character.isUpperCase(currentChar)) {
                base = 'A';
            } else if (Character.isLowerCase(currentChar)) {
                base = 'a';
            } else {
                encoded += currentChar;
                continue;
            }
            char newChar = (char) ( ( (currentChar - base) + key) % 26 + base);
            encoded += newChar;
        }
            return encoded;
    }
    
    public static String decode (String cipherText, int key) {
        String decoded = "";
        for (int i = 0; i < cipherText.length (); i++) {
            char currentChar = cipherText.charAt (i);
            char base = 0;
            if (Character.isUpperCase(currentChar)) {
                base = 'A';
            } else if (Character.isLowerCase(currentChar)) {
                base = 'a';
            } else {
                decoded += currentChar;
                continue;
            }
            char newChar = (char) ( ( (currentChar - base) - key + 26) % 26 + base);
            decoded += newChar;
        }
            return decoded;
    }
    
    public static void main (String [] args) {
        String message = "Look at him!";
        int key = 9;
        String encodedMessage = encode (message, key);
        System.out.println ("Encoded:" + encodedMessage);
        String decodedMessage = decode (encodedMessage, key);
        System.out.println ("Decoded:" + decodedMessage);
    }
}