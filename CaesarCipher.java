import java.util.ArrayList;
public class CaesarCipher{
    public static void main(String [] args){
        System.out.println(encode("Zoo",2)); // test encode
        System.out.println(decode(encode("Zoo",2),2));// test decode
        
        
        
        
    }
    
    public static String encode(String plainText, int key) {
    String str = "";

    for (int i = 0; i < plainText.length(); i++) {
        char letter = plainText.charAt(i);
        
        if (!Character.isLetter(letter)) {
            str += letter; // nonletter
        } 
        else if (letter >= 'A' && letter <= 'Z') {
            
            char newLetter = (char) ((letter - 'A' + key) % 26 + 'A'); // Upper-case letter
            str += newLetter;
        }
        else {

            char newLetter = (char) ((letter - 'a' + key) % 26 + 'a'); // lower-case letter
            str += newLetter;
        }
    }

    return str;
}

public static String decode(String text, int key){
    String str = "";
    for (int i = 0; i< text.length();i++){
        char letter = text.charAt(i);
        if (!Character.isLetter(letter)) str += letter;
        
        else if(Character.isUpperCase(letter)){
            char base = 'A';
            letter -= base;
            letter = (char)((letter - key + 26)%26);
            str += (char)(letter + base);
            
            
        }
        
        else{
            char base = 'a';
            letter  -= base;
            letter = (char)((letter - key + 26)%26);
            str += (char)(letter + base);
            
            
        }
        
        
    }
    return str;
    
    
    
}


    
}