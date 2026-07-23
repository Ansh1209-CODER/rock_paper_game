package practice.com;

import java.util.Random;
import java.util.Scanner;

public class rock_paper_game {
    static void main(String[] args) {
        System.out.println("enter 1 for rock 2 for scissor 3 for paper");
        Scanner sc=new Scanner(System.in);
        int user_input= sc.nextInt();
        Random ran=new Random();
        int computer_input= ran.nextInt(3);
        if(user_input==computer_input){
            System.out.println("match draw");
        } else if (user_input==1 && computer_input==2 ) {
            System.out.println("you win");
        }
        else if (user_input==2 && computer_input==3 ) {
            System.out.println("you win");
        }
        else if (user_input==3 && computer_input==1 ) {
            System.out.println("you win");
        }
        else {
            System.out.println("computer will win");
        }
    }
}
