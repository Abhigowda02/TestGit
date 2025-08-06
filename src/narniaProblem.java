import java.util.Scanner;

public class narniaProblem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n1= sc.nextInt();
       int sum=0;
        while(n1 !=0){
            sum += n1%10;
            n1 = n1/10;

        }
        System.out.println(sum);
    }
}
