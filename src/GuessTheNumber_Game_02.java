import java.util.Random;
import java.util.Scanner;
class Game1{
    int R;
    int TUI;
    int i =1;
    public Game1(){
        Random r = new Random();
        int Rr = r.nextInt(101);
        R=Rr;
    }
    public int getRandomNum(){
        return R;
    }
    public void TakeUserInput(int x){
        TUI=x;
    }
    public int getTakeUserInput(){
        return TUI;
    }
    public int IsCorrectNum(){
        if(getRandomNum()==getTakeUserInput()){
            return 1;
        } else if (getRandomNum()>getTakeUserInput()) {
            return 2;
        } else if (getRandomNum()<getTakeUserInput()) {
            return 3;
        }else {
            System.out.println();
            return 0;
        }
    }
    public void setNoOfGuess(){
        i+=1;
    }
    public int getNoOfGuess(){
        return i;
    }
}

public class GuessTheNumber_Game_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Game1 G = new Game1();
        // this below print function number select by computer using random number package
        // System.out.println("THE NUMBER TO GUESS,IS FOR CHECK: "+G.getRandomNum());
        System.out.println("-----------------PLAYING-------------------");
        System.out.println("----------GUESS THE NUMBER GAME!!----------");
        System.out.print("GUESS THE NUMBER:  ");
        int b =sc.nextInt();
        G.TakeUserInput(b);
        while(true){
            if(1==G.IsCorrectNum()){
                System.out.println("<<<<<<<<<<<>>>>>>>>>>");
                System.out.println("---------------------");
                System.out.println("!!!!---YOU WON---!!!!");
                System.out.println("---------------------");
                System.out.println("<<<<<<<<<<<>>>>>>>>>>");
                break;
            } else if (2==G.IsCorrectNum()) {
                System.out.println("NUMBER IS GREATER THAN YOU ENTERED THE NUMBER !!! ");
                System.out.println("ENTER NUMBER AGAIN BUT GUESS CORRECT THIS TIME !");
                int c=sc.nextInt();
                G.TakeUserInput(c);
                G.setNoOfGuess();
            }
            else if (3==G.IsCorrectNum()) {
                System.out.println("NUMBER IS LESSER THAN YOU ENTERED THE NUMBER !!! ");
                System.out.println("ENTER NUMBER AGAIN BUT GUESS CORRECT THIS TIME !");
                int c = sc.nextInt();
                G.TakeUserInput(c);
                G.setNoOfGuess();
            }else {
                System.out.println();
            }
        }
        System.out.println("NUMBER OF TIME YOU GUESS!!");
        System.out.println(G.getNoOfGuess());
    }
}
