import java.util.Random;
import java.util.Scanner;
public class GuessNumberGame {
    public static void main(String[] args){
        Scanner Sc=new Scanner(System.in);
        Random ran=new Random();
        int guess=0;
        int attamps=0;
        int number=ran.nextInt(100)+1;

        while(guess!=number){
            System.out.println("-:Welcome to the Guess the Number Game:-");
            System.out.println("=============================================");
            System.out.println("I have choosen a Number between (1 to 100)");
            System.out.println("Would you like to guess it :");
            System.out.print("Enter Your Number :");
             guess=Sc.nextInt();
             attamps++;
             if(guess>number){
                System.out.println("Too big! Try Again");
             }
             else if(guess<number){
                System.out.println("Too Small! try Again");}
            else{
                System.out.println("Correct! you guessed it");
                System.out.println("Number of Attamps : "+attamps);
                System.out.println("-:Thank you for Playing-:");
                System.out.println("============================================");
             }
        }
    }
    
}
