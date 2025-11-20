public class vigenerecipher
{    
    public static String encode(String plainText, String keyword) {
        String result = "";
        int keywordIndex = 0;
        
        for (int i = 0; i < plainText.length(); i++) {
            char currentChar = plainText.charAt(i);
            if (Character.isLetter(currentChar)) {
                char baseChar;
                if (Character.isUpperCase(currentChar)) {
                    baseChar = 'A';
                } else {
                    baseChar = 'a';
                }
                
                char keywordChar = keyword.charAt(keywordIndex % keyword.length());
                int shiftAmount = Character.toLowerCase(keywordChar) - 'a';
                char encodedChar = (char) (((currentChar - baseChar + shiftAmount) % 26) + baseChar);
                result += encodedChar;
                
                keywordIndex++;
            } else {
                result += currentChar;
            }
        }
        
        return result;
    }
    
    public static String decode(String cipherText, String keyword) {
        String result = "";
        int keywordIndex = 0;
        
        for (int i = 0; i < cipherText.length(); i++) {
            char currentChar = cipherText.charAt(i);
            
            if (Character.isLetter(currentChar)) {
                char baseChar;
                if (Character.isUpperCase(currentChar)) {
                    baseChar = 'A';
                } else {
                    baseChar = 'a';
                }
                
                char keywordChar = keyword.charAt(keywordIndex % keyword.length());
                int shiftAmount = Character.toLowerCase(keywordChar) - 'a';
                char decodedChar = (char) (((currentChar - baseChar - shiftAmount + 26) % 26) + baseChar);
                result += decodedChar;
                
                keywordIndex++;
            } else {
                result += currentChar;
            }
        }
        
        return result;
    }
 
    public static void main(String[] args) {
        String testMessage = "SixSeven!";
        String key = "sea";
        System.out.println("Original message: " + testMessage);
        
        String encrypted = encode(testMessage, key);
        System.out.println("Encoded: " + encrypted);
        
        String decrypted = decode(encrypted, key);
        System.out.println("Decoded: " + decrypted);

        if (testMessage.equals(decrypted)) {
            System.out.println("Success! Encoding and decoding worked correctly.");
        }
    }
}