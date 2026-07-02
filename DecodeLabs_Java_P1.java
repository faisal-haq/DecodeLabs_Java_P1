import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;
public class DecodeLabs_Java_P1 {
    public static void main(String[] args) {
       Random random=new Random();
       Scanner sc=new Scanner(System.in);
       char playagain;
       do{
        int secret =random.nextInt(100) + 1;
       int check=0,a=0;
       while(check!=secret){
        System.out.println("guees a number between 1 and 100");
        try {
        check=sc.nextInt();
        a++;
        if(check==secret){
            System.out.println("congratulation ! you guessed the correct number:" +check);
        }
        else if(check>secret){
            System.out.println("too high! try a lower number");
        }
        else if(check<secret){
            System.out.println("too low! try a higher number");
        }
        } catch (InputMismatchException e) {
            System.out.println("invalid input! please enter a number");
            sc.next();
        }
       }
       System.out.println("number of guesses " +a);
       System.out.println("game over");
       System.out.println("do you want to play again ? (Y/N):");
       playagain = sc.next().charAt(0);
      } while(playagain == 'Y'|| playagain == 'y');
      System.out.println("thank you for playing");
       sc.close();
    }
}
