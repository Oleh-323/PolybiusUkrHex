package lab1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class PolybiusUkrHex {

static final char[][] square =  {
        {'А','Б','В','Г','Ґ','Д'},
        {'Е', 'Є', 'Ж', 'З', 'И', 'І'},
        {'Ї', 'Й', 'К', 'Л', 'М', 'Н'},
        {'О', 'П', 'Р', 'С', 'Т', 'У'},
        {'Ф', 'Х', 'Ц', 'Ч', 'Ш', 'Щ'},
        {'Ь', 'Ю', 'Я', '.', ',', '\''}
    };


private static final Map<Character, Integer> polybiusMap = new HashMap<Character, Integer>();

static {
    for (int i = 0; i < square.length; i++) {
        for (int j = 0; j < square[i].length; j++) {
            int code= (i+1)*10+j+1;
            polybiusMap.put(square[i][j], code);
        }
    }polybiusMap.put(' ',-1);
}

    public static String encryptToHex(String plainText) {
        StringBuilder result = new StringBuilder();

        plainText = plainText.toUpperCase(Locale.ROOT);

        for(char ch:plainText.toCharArray()) {
            if(!polybiusMap.containsKey(ch)) {
                continue;
            }
            int code = polybiusMap.get(ch);
            if (code == -1) {
                result.append("   ");
            } else {
                String hex = Integer.toHexString(code).toUpperCase(Locale.ROOT);
                result.append(hex).append(" ");
            }
        }return result.toString().trim();
    }
    public static String decryptFromHex(String hexText) {
        StringBuilder result = new StringBuilder();

        String[] parts = hexText.trim().split("\\s+");

        for (String part : parts) {
            if (part.isBlank()) continue;

            int code = Integer.parseInt(part, 16);
            int row = code / 10;
            int col = code % 10;

            if (row >= 1 && row <= 6 && col >= 1 && col <= 6) {
                result.append(square[row - 1][col - 1]);
            } else {
                result.append('?');
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть текст для шифрування: ");
        String input = sc.nextLine();

        String encrypted = encryptToHex(input);
        System.out.println("Шифротекст (HEX): " + encrypted);

        System.out.print("Введіть HEX для дешифрування: ");
        String hexInput = sc.nextLine();

        String decrypted = decryptFromHex(hexInput);
        System.out.println("Дешифрований текст: " + decrypted);

        sc.close();
    }








}
