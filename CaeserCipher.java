import java.util.Scanner;

public class CaeserCipher {
    public static void main ( String [] args){

         Scanner sc = new Scanner(System.in);
        String plainText = "";
        String cipherText = "";
        System.out.print("Enter 1 for Encryption, 2 for Decryption: ");
        int choice = sc.nextInt();
        System.out.print("Enter Your Key for Encryption/Decryption: ");
        int key = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter UpperCase text to encrypt, without spaces: ");
            plainText = sc.next();
            for (int i = 0; i < plainText.length(); i++) {
                cipherText += (char) (( plainText.charAt(i) - 'A' + key) % 26 + 'A');
            }
            System.out.print("your cypherText Is: " + cipherText);
        } 
        else if (choice == 2) {
            System.out.print("Enter UpperCase text to decrypt, without spaces: ");
            cipherText = sc.next();
            for (int i = 0; i < cipherText.length(); i++) {
                plainText += (char) ((cipherText.charAt(i) - 'A' - key + 26) % 26 + 'A');
            }
            System.out.print("your Plain Text Is: " + plainText);
        }
        
    } 
}
