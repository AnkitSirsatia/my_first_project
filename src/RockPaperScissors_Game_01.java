import java.util.Scanner;
import java.util.Random;
public class RockPaperScissors_Game_01 {
    public static void main(String[] args) {
        // Creating the instance of Random class
        Random R = new Random();
        // Generate random integers in range 0 to 999
        int r = R.nextInt(3);

        // Taking input from user with in switch
        Scanner sc = new Scanner(System.in);
        System.out.print("-------------------------\nENTER YOUR CHOICE-->\n-------------------------\nRock -> Enter 0\nPaper -> Enter 1\nScissor -> Enter 2\n-------------------------\nEnter _?     ");
        int i =sc.nextInt();
        System.out.println("-------------------------");

        // game logic
        switch (i){
            case 0:
                System.out.println("Your Choice is Rock");
                switch (r){
                    case 0:
                        System.out.println("Computer Choice is Rock");
                        System.out.println("-------------------------");
                        System.out.println("tie");
                        System.out.println("-------------------------");
                        break;
                    case 1:
                        System.out.println("Computer Choice is Paper");
                        System.out.println("-------------------------");
                        System.out.println("you loss");
                        System.out.println("-------------------------");
                        break;
                    case 2:
                        System.out.println("Computer Choice is scissor");
                        System.out.println("-------------------------");
                        System.out.println("you won");
                        System.out.println("-------------------------");
                        break;
                }
                break;
            case 1:
                System.out.println("Your choice is Paper");
                switch (r){
                    case 0:
                        System.out.println("Computer Choice is Rock");
                        System.out.println("-------------------------");
                        System.out.println("you won");
                        System.out.println("-------------------------");
                        break;
                    case 1:
                        System.out.println("Computer Choice is Paper");
                        System.out.println("-------------------------");
                        System.out.println("tie");
                        System.out.println("-------------------------");
                        break;
                    case 2:
                        System.out.println("Computer Choice is scissor");
                        System.out.println("-------------------------");
                        System.out.println("you loss");
                        System.out.println("-------------------------");
                        break;
                }
                break;
            case 2:
                System.out.println("Your Choice is Scissor");
                switch (r){
                    case 0:
                        System.out.println("Computer Choice is Rock");
                        System.out.println("-------------------------");
                        System.out.println("you loss");
                        System.out.println("-------------------------");
                        break;
                    case 1:
                        System.out.println("Computer Choice is Paper");
                        System.out.println("-------------------------");
                        System.out.println("you won");
                        System.out.println("-------------------------");
                        break;
                    case 2:
                        System.out.println("Computer Choice is scissor");
                        System.out.println("-------------------------");
                        System.out.println("tie");
                        System.out.println("-------------------------");
                        break;
                }
                break;
            default:
                System.out.println("Please Enter Number in Given Range!\nThanks a lot Try Again!");

        }


    }
}
