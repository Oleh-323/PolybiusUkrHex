package lab4;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class LSBSteganography {

    public static String textToBits(String text) {
        StringBuilder bits = new StringBuilder();
        text += "||";

        for (char c : text.toCharArray()) {
            String bin = String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0');
            bits.append(bin);
        }

        return bits.toString();
    }

    public static void encode(String inputPath, String message, String outputPath) throws Exception {
        BufferedImage img = ImageIO.read(new File(inputPath));

        String bits = textToBits(message);
        int bitIndex = 0;

        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {

                if (bitIndex >= bits.length()) break;

                int pixel = img.getRGB(x, y);

                int blue = pixel & 0xFF;

                int bit = bits.charAt(bitIndex) - '0';
                blue = (blue & 0xFE) | bit;

                pixel = (pixel & 0xFFFFFF00) | blue;

                img.setRGB(x, y, pixel);

                bitIndex++;
            }
        }

        ImageIO.write(img, "png", new File(outputPath));
        System.out.println("Encoded!");
    }

    public static String decode(String path) throws Exception {
        BufferedImage img = ImageIO.read(new File(path));

        StringBuilder bits = new StringBuilder();
        StringBuilder text = new StringBuilder();

        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {

                int pixel = img.getRGB(x, y);
                int blue = pixel & 0xFF;

                bits.append(blue & 1);

                if (bits.length() == 8) {
                    char c = (char) Integer.parseInt(bits.toString(), 2);
                    text.append(c);
                    bits.setLength(0);

                    if (text.toString().endsWith("||")) {
                        return text.substring(0, text.length() - 2);
                    }
                }
            }
        }

        return "Not found";
    }

    public static void main(String[] args) throws Exception {
        encode("D:\\LPNU\\PolybiusUkrHex\\src\\lab4\\input.png", "Secret123", "output.png");

        String decoded = decode("output.png");
        System.out.println("Decoded: " + decoded);
    }
}