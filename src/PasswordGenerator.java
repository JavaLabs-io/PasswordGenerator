import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator{

    public static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    public static final String NUMBERS = "1234567890";
    public static final String SYMBOLS = " !@#$%^&*()_+";

    public static String generatePassword(int length){

        String characters = UPPERCASE + LOWERCASE + NUMBERS + SYMBOLS;

        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < length; i++){
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter password length: ");
        int length = sc.nextInt();

        System.out.println("\nPassword successfully generated: " + generatePassword(length));
        //System.out.println(generatePassword(length));
    }
}