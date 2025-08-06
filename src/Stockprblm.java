import java.util.Scanner;

public class Stockprblm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter previous value : ");
        float n1= sc.nextFloat();
        System.out.println("enter current value : ");
        float n2 = sc.nextFloat();
        System.out.println("previous value : " + n1);
        System.out.println("current value : " + n2);

        double change = ((n2 -n1)/n1)*100;

        if(change > 10.0){
            System.out.println("buy");
        }
        else if(change >= 5.0){
            System.out.println("hold");
        }
        else if(change < -5.0){
            System.out.println("sell");
        }


    }
}
