public class VigenreCipher{
    public static void main(String [] args){
        System.out.println(encode("ATTA123CKATDAWN", "LEMON"));
        String cipher = (encode("ATTA123CKATDAWN", "LEMON"));
        System.out.println(decode(cipher,"LEMON"));
        
        
    }
    
    public static String encode(String plainText, String key){
        String str = "";
        int k = 0;
        for (int i = 0; i < plainText.length();i++){
            char letter = plainText.charAt(i);
            char keyChar = key.charAt(k%key.length());
            
            if (!(Character.isLetter(letter))) {
                str += letter;
                continue;
                
            }
            
            if (Character.isUpperCase(keyChar)){
                keyChar -= 'A';
                
            }
            else{
                keyChar -= 'a';
                
            }
        
            
            if(Character.isUpperCase(letter)){
                int base = 'A';
                letter -= base;
                letter = (char)((keyChar + letter)%26 + base);
                str += letter;  
                k++;
            }
            
            else{
                int base = 'a';
                letter -= base;
                letter = (char)((keyChar + letter)%26 + base);
                str += letter; 
                k++;
                
            }
            
        }
        
        return str;
        
    }
    
    public static String decode(String text, String key){
        String str = "";
        int k = 0;
        for(int i = 0; i<text.length();i++){
            char letter = text.charAt(i);
            char keyChar = key.charAt(k%key.length());
            if(!(Character.isLetter(letter))) {
                str += letter;
                continue;
            }
            
            if (Character.isUpperCase(keyChar)) keyChar -= 'A';
            
            else keyChar -= 'a';
            
            if(Character.isUpperCase(letter)){
                int base = 'A';
                letter -= base;
                letter = (char)((letter-keyChar+26)%26 + base);
                str += letter;
                k++;
                
                
            }
            
             else{
                int base = 'a';
                letter -= base;
                letter = (char)((letter-keyChar+26)%26 + base);
                str += letter;
                k++;
                
                
            }
            
            
            
        }
        
        return str;
        
        
    }
    
}