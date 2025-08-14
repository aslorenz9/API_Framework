package util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.*;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class AESEncryption {

    private static final String ALGORITMO = "AES/CBC/PKCS5Padding";
    private static final String CODIFICACION = "UTF-8";

    public static String encrypt(String plaintext, String keyHex) throws GeneralSecurityException, IOException {
        byte[] raw = HexStringToByteArray(keyHex);
        validarLongitudClave(raw);

        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance(ALGORITMO);
        cipher.init(Cipher.ENCRYPT_MODE, skeySpec);

        byte[] cipherText = cipher.doFinal(plaintext.getBytes(CODIFICACION));
        byte[] iv = cipher.getIV();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        outputStream.write(iv);
        outputStream.write(cipherText);

        return Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }

    public static String decrypt(String encodedData, String keyHex) throws GeneralSecurityException, IOException {
        byte[] encryptedData = Base64.getDecoder().decode(encodedData);
        byte[] raw = HexStringToByteArray(keyHex);
        validarLongitudClave(raw);

        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance(ALGORITMO);

        byte[] iv = Arrays.copyOfRange(encryptedData, 0, 16);
        byte[] cipherText = Arrays.copyOfRange(encryptedData, 16, encryptedData.length);

        cipher.init(Cipher.DECRYPT_MODE, skeySpec, new IvParameterSpec(iv));
        byte[] plainTextBytes = cipher.doFinal(cipherText);

        return new String(plainTextBytes, CODIFICACION);
    }

    private static byte[] HexStringToByteArray(String hexString) {
        if (hexString == null || hexString.isEmpty()) return new byte[]{};
        if (hexString.length() % 2 != 0) hexString = "0" + hexString;

        int length = hexString.length() / 2;
        byte[] d = new byte[length];
        for (int i = 0; i < length; i++) {
            int pos = i * 2;
            d[i] = (byte) (charToByte(hexString.charAt(pos)) << 4 | charToByte(hexString.charAt(pos + 1)));
        }
        return d;
    }

    private static byte charToByte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(Character.toUpperCase(c));
    }

    private static void validarLongitudClave(byte[] keyBytes) {
        if (keyBytes.length != 16 && keyBytes.length != 32) {
            throw new IllegalArgumentException("Clave AES inválida. Debe tener 128 bits (16 bytes) o 256 bits (32 bytes).");
        }
    }
}
