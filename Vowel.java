import java.util.Scanner;

public class Vowel {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Character");
        char ch = sc.next().charAt(0);


        if(ch == 'a' || ch == 'e' ||
           ch == 'i' || ch == '0' ||
           ch == 'u' || ch == 'A' ||
           ch == 'E' || ch == 'I' ||
           ch == 'O' || ch == 'U' ){
            System.out.println("vowel");
           }
           else if((ch >= 'a' && ch <= 'z') ||
                   (ch >= 'A' && ch <=  'Z')){
              System.out.println("Consonant");

                }
                else{
                    System.out.println("Invalid Character");
                }
        
        sc.close();
    }
}
