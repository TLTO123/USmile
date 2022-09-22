/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import java.awt.event.KeyEvent;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.JOptionPane;
import org.apache.commons.codec.binary.Base64;

/**
 * is the main class of the "CValidacionesComunes" Controller in which the
 * following methods are used
 *
 * @author alexm
 */
public class CValidacionesComunes {

    String secretKey = "Uhlelo";
    static Character s;

//    public static String getMD5(String input) {
//        try {
//            MessageDigest md = MessageDigest.getInstance("MD5");
//            byte[] messageDigest = md.digest(input.getBytes());
//            BigInteger number = new BigInteger(1, messageDigest);
//            String hashtext = number.toString(16);
//
//            while (hashtext.length() < 32) {
//                hashtext = "0" + hashtext;
//            }
//            return hashtext;
//        } catch (NoSuchAlgorithmException e) {
//            throw new RuntimeException(e);
//        }
//    }
    
    /**
     *is a String method that encrypt a code chain
     * @param cadena
     * @return
     */
    public String ecnode(String cadena) {
        String encriptacion = "";
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[] llavePassword = md5.digest(secretKey.getBytes("utf-8"));
            byte[] BytesKey = Arrays.copyOf(llavePassword, 24);
            SecretKey key = new SecretKeySpec(BytesKey, "DESede");
            Cipher cifrado = Cipher.getInstance("DESede");
            cifrado.init(Cipher.ENCRYPT_MODE, key);
            byte[] plainTextBytes = cadena.getBytes("utf-8");
            byte[] buf = cifrado.doFinal(plainTextBytes);
            byte[] base64Bytes = Base64.encodeBase64(buf);
            encriptacion = new String(base64Bytes);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Algo salió mal");
        }
        return encriptacion;
    }

    /**
     * is a String method that decrypt a code chain
     * @param cadenaEncriptada
     * @return 
     */
    public String deecnode(String cadenaEncriptada) {
        String desencriptacion = "";
        try {
            byte[] message = Base64.decodeBase64(cadenaEncriptada.getBytes("utf-8"));
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[] digestOfPassword = md5.digest(secretKey.getBytes("utf-8"));
            byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
            SecretKey key = new SecretKeySpec(keyBytes, "DESede");
            Cipher decipher = Cipher.getInstance("DESede");
            decipher.init(Cipher.DECRYPT_MODE, key);
            byte[] plainText = decipher.doFinal(message);
            desencriptacion = new String(plainText, "UTF-8");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Algo salió mal");
        }
        return desencriptacion;
    }

    /**
     * is a boolean methhod that verify that a email had every kind of letter, symbol and numbers
     * @param email
     * @return 
     */
    public static boolean ValidarEmail(String email) {
        // Patron para validar el email
        Pattern pattern = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        Matcher mather = pattern.matcher(email);
        return mather.find();
    }

    /**
     * is a boolean methhod that verify that phone number only had numbers and "-"
     * @param telefono
     * @return 
     */
    public static boolean ValidarTelefono(String telefono) {
        // Patron para validar el telefono
        Pattern pattern = Pattern.compile("^(\\d{4}[-])\\d{4}$");
        Matcher mather = pattern.matcher(telefono);
        return mather.find();
    }

    /**
     * is a boolean methhod that verify that DUI number only had numbers and "-"
     * @param dui
     * @return 
     */
    public static boolean ValidarDUI(String dui) {
        // Patron para validar el dui
        Pattern pattern = Pattern.compile("^(\\d{8}[-])\\d{1}$");
        Matcher mather = pattern.matcher(dui);
        return mather.find();
    }

    /**
     * is a boolean methhod that verify that name and last name only can be written by letters and space
     * @param texto
     * @return 
     */
    public static boolean ValidarNombresApellidos(String texto) {
        // Patron para validar el nombre
        Pattern pattern = Pattern.compile("^([A-Z]{1}[a-z\\u00E0-\\u00FC\\u00f1\\u00d1]*)[ ]([A-Z]{1}[a-z\\u00E0-\\u00FC\\u00f1\\u00d1]*)$");
        Matcher mather = pattern.matcher(texto);
        return mather.find();
    }

    /**
     *is a boolean methhod that verify that NIT only had numbers 
     * @param nit
     * @return 
     */
    public static boolean ValidarNIT(String nit) {
        // Patron para validar el NIT
        Pattern pattern = Pattern.compile("^(\\d{4}[-])(\\d{6}[-])(\\d{3}[-])\\d{1}$");
        Matcher mather = pattern.matcher(nit);
        return mather.find();
    }

    /**
     * is a boolean methhod that verify that NCR only had numbers 
     * @param nrc
     * @return 
     */
    public static boolean ValidarNRC(String nrc) {
        // Patron para validar el NCR
        Pattern pattern = Pattern.compile("^(\\d{6}[-])\\d{1}$");
        Matcher mather = pattern.matcher(nrc);
        return mather.find();
    }

    /**
     * is a boolean methhod that verify that NIT only had letters 
     * @param evt 
     */
    public static void SoloLetras(KeyEvent evt) {
        // Crear evento keyTyped 
        s = evt.getKeyChar();
        if (!Character.isLetter(s) && s != KeyEvent.VK_SPACE) {
            evt.consume();
        }
    }
}
