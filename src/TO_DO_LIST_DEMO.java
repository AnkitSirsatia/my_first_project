// Small Project To-Do List
// Key components
import java.util.ArrayList;
import java.util.Scanner;

public class TO_DO_LIST_DEMO{
    static void main(String[] args) {
        ArrayList<String> ToDo = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean con = true;
        do{
            System.out.println("-------TO-DO-LIST---------");
            System.out.println("------ADD : PRESS 1-------");
            System.out.println("----REMOVE: PRESS 2-------");
            System.out.println("-----SHOW : PRESS 3 ------");
            System.out.println("-----EXIT : PRESS 4 ------");
            System.out.print("PLEASE ENTER YOUR CHOICE: ");

            try{
                int num = sc.nextInt();
                sc.nextLine(); //--FIX NEW LINE BUG

                if(num==1){
                    System.out.println("Add Element - ");
                    String a = sc.nextLine(); // ---> THIS LINE GIVE ERROR
                    ToDo.add(a);
                    System.out.println("ADD SUCCESSFULLY");
                } else if (num == 2) {
                    System.out.println("PlEASE ENTER ELEMENT NUMBER TO DELETE:  ");
                    int a = sc.nextInt();
                    if(a>0 && a<= ToDo.size()){
                        String b =ToDo.remove(a-1);
                        System.out.println(b+" REMOVE SUCCESSFULLY");
                    }else{
                        System.out.println("Invalid element number!");
                    }
                } else if (num == 3) {
                    if(ToDo.isEmpty()){
                        System.out.println("TO-DO-LIST IS EMPTY");
                    }else{
                        for(int i = 0; i<ToDo.size();i++){
                            System.out.println((i+1)+") "+ToDo.get(i));
                        }}
                }else if (num == 4){
                    con = false;
                    System.out.println("Exiting.....Goodbye!");
                }else{
                    System.out.println("Error!! Enter correct choice :)");
                }
            } catch (Exception e) {
                System.out.println("Enter Valid Input");
                sc.nextLine(); // --> handle error
            }
        }while (con);
        sc.close();
    }

}
