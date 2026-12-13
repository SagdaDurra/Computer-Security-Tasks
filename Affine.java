import java.util.Scanner;

public class Affine {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        String plainText = "" ;
        String cipherText = "" ;
        int result = 26 ;
        System.out.print("Enter the two keys (a , b) each in a new line : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        //System.out.print("Enter 1 for encryption, 2 for decryption: ");
        //int choice = sc.nextInt() ;
        int temp = a ;
        int multinv = 0 ;
        boolean stop = true ;

        while(temp != 0){
           //result = result % temp ;
           //temp = result ;
           int remainder = result % temp;
           result = temp;
           temp = remainder;
        }

        if (result == 1){
            System.out.print("Enter 1 for encryption, 2 for decryption: ");
            int choice = sc.nextInt() ;
            if (choice == 1) {
            System.out.print("Enter uppercase text to encrypt without spaces : ");
            plainText = sc.next() ;
            for(int i = 0 ; i < plainText.length() ; i++){
                cipherText += (char) (( a * plainText.charAt(i) - 'A' + b) % 26 + 'A');
            }
            System.out.print("your cypherText Is: " + cipherText);
        } else if (choice == 2){
            System.out.print("Enter uppercase text to decrypt without spaces : ");
            cipherText = sc.next() ;
            while(stop){
                multinv++ ;
                if ((multinv*a)%26 == 1){
                    stop = false ;
                }
            }
            for(int i = 0 ; i < cipherText.length() ; i++){
                plainText += (char) (multinv * (cipherText.charAt(i) - 'A' - b + 26) % 26 + 'A');
            }
            System.out.print("your Plain Text Is: " + plainText);
        }
        } else {
            System.out.print("a must be coprime with 26");  
        }
    }
}
