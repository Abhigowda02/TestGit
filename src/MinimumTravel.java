import java.util.Scanner;

import static java.lang.Math.sqrt;

public class MinimumTravel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the nth floor");
        int n = sc.nextInt();
        System.out.println("enter velocity of stairs");
        double v1= sc.nextDouble();
        System.out.println("enter velocity of elevator");
        double v2= sc.nextDouble();

        double elevator = (2*n )/ v2;
        double stairs = (sqrt(2))*n/v1;

        if(elevator<stairs){
            System.out.println("elevator");
        }
        else{
            System.out.println("stairs");
        }
    }
    }

