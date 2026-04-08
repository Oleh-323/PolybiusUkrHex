package lab3;
import java.math.BigInteger;
import java.util.*;

public class Lab3 {

    // Алфавіт (як у таблиці)
    private static final Map<Character, Integer> charToCode = new HashMap<>();
    private static final Map<Integer, Character> codeToChar = new HashMap<>();

    static {
        String alphabet = "АБВГДЕЄЖЗИІЙКЛМНОПРСТУФХЦЧШЩЬЮЯ 0123456789";
        for (int i = 0; i < alphabet.length(); i++) {
            char ch = alphabet.charAt(i);
            charToCode.put(ch, i + 1);
            codeToChar.put(i + 1, ch);
        }
    }

    public static void main(String[] args) {

        // === Варіант 4 ===
        int p = 23;
        int q = 61;

        BigInteger P = BigInteger.valueOf(p);
        BigInteger Q = BigInteger.valueOf(q);

        BigInteger n = P.multiply(Q); // n = p*q
        BigInteger phi = (P.subtract(BigInteger.ONE)).multiply(Q.subtract(BigInteger.ONE));

        // e = найбільше просте < p (тобто 19)
        BigInteger e = BigInteger.valueOf(19);

        // d = обернене до e по модулю phi
        BigInteger d = e.modInverse(phi);

        System.out.println("Public key (e, n): " + e + ", " + n);
        System.out.println("Private key (d, n): " + d + ", " + n);

        String message = "РКЦ24П";
        System.out.println("\nOriginal: " + message);

        // === Шифрування ===
        List<BigInteger> encrypted = new ArrayList<>();

        for (char ch : message.toCharArray()) {
            int code = charToCode.get(ch);
            BigInteger m = BigInteger.valueOf(code);

            BigInteger c = m.modPow(e, n);
            encrypted.add(c);
        }

        System.out.println("Encrypted: " + encrypted);

        // === Дешифрування ===
        StringBuilder decrypted = new StringBuilder();

        for (BigInteger c : encrypted) {
            BigInteger m = c.modPow(d, n);
            int code = m.intValue();

            decrypted.append(codeToChar.get(code));
        }

        System.out.println("Decrypted: " + decrypted);
    }
}
