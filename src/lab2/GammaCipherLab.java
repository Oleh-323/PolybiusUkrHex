package lab2;
import java.util.HashMap;
import java.util.Map;

public class GammaCipherLab {

     private static final String ALPHABET = "АБВГҐДЕЄЖЗИІЇЙКЛМНОПРСТУФХЦЧШЩЬЮЯ_0123456789";
    private static final int N = ALPHABET.length(); // 44

    private static final Map<Character, Integer> charToCode = new HashMap<>();
    private static final Map<Integer, Character> codeToChar = new HashMap<>();

    static {
        for (int i = 0; i < ALPHABET.length(); i++) {
            int code = i + 1;
            char ch = ALPHABET.charAt(i);
            charToCode.put(ch, code);
            codeToChar.put(code, ch);
        }
    }

    public static String repeatGamma(String gamma, int length) {
        StringBuilder repeated = new StringBuilder();

        for (int i = 0; i < length; i++) {
            repeated.append(gamma.charAt(i % gamma.length()));
        }

        return repeated.toString();
    }

    public static String encrypt(String text, String gamma) {
        text = text.toUpperCase();
        gamma = gamma.toUpperCase();

        String fullGamma = repeatGamma(gamma, text.length());
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char textChar = text.charAt(i);
            char gammaChar = fullGamma.charAt(i);

            Integer textCode = charToCode.get(textChar);
            Integer gammaCode = charToCode.get(gammaChar);

            if (textCode == null || gammaCode == null) {
                throw new IllegalArgumentException("Символ відсутній в алфавіті: "
                        + textChar + " або " + gammaChar);
            }

            int encryptedCode = (textCode + gammaCode) % N;
            if (encryptedCode == 0) {
                encryptedCode = N;
            }

            result.append(codeToChar.get(encryptedCode));
        }

        return result.toString();
    }

    public static String decrypt(String cipherText, String gamma) {
        cipherText = cipherText.toUpperCase();
        gamma = gamma.toUpperCase();

        String fullGamma = repeatGamma(gamma, cipherText.length());
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < cipherText.length(); i++) {
            char cipherChar = cipherText.charAt(i);
            char gammaChar = fullGamma.charAt(i);

            Integer cipherCode = charToCode.get(cipherChar);
            Integer gammaCode = charToCode.get(gammaChar);

            if (cipherCode == null || gammaCode == null) {
                throw new IllegalArgumentException("Символ відсутній в алфавіті: "
                        + cipherChar + " або " + gammaChar);
            }

            int textCode = (cipherCode - gammaCode + N) % N;
            if (textCode == 0) {
                textCode = N;
            }

            result.append(codeToChar.get(textCode));
        }

        return result.toString();
    }

    public static void main(String[] args) {
        //String gamma = "БІЛОСЛАВ";
        //String text = "АМУРЗЕТ_35000_ШТ";

        String gamma = "ДАНИЛО";
        String text = "7ОЯМ_ДННР3АНФАЕ5";


        String encrypted = encrypt(text, gamma);
        String decrypted = decrypt(encrypted, gamma);

        System.out.println("Алфавіт:     " + ALPHABET);
        System.out.println("Повідомлення:" + text);
        System.out.println("Гамма:       " + gamma);
        System.out.println("Шифротекст:  " + encrypted);
        System.out.println("Розшифровка: " + decrypted);
    }
}
