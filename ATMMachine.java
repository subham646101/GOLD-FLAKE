import java.util.Scanner;

class ATM{

    float Balance;
    int Pin = 832101;

public void checkpin(){
    System.out.println("enter your pin");
    Scanner sc = new Scanner(System.in);
    int enteredpin = sc.nextInt();
    if(enteredpin==Pin){
        menu();
    }
    else{
        System.out.println("enter a valid pin");
    }
}

public void menu(){
    System.out.println("ENTER YOUR CHOICE");
    System.out.println("1. check a/c balance");
    System.out.println("2. deposite money");
    System.out.println("EXIT");

    Scanner sc = new Scanner(System.in);
    int opt = sc.nextInt();{
        if(opt == 1){
            checkbalance();
        }
       else if (opt == 2){
            withdrawmoney();
            
        }
        else if (opt == 3){
            depositemoney();
        }
        else if (opt == 4){
            break;
        }
        else{
            System.out.println("enter a vaild choice");
        }
    }
    public void checkbalance(){
        System.out.println("balance: " +balance);
        menu();
    }
        public void checkbalance(){
        System.out.println("balance: " +balance);
        menu();
    }
    
}
}

public class ATMMachine {
    public static void main(String[] args) {
        
    }
}
