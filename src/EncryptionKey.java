
    import java.util.Scanner;

    public class EncryptionKey {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number (message):");
            int number = sc.nextInt();
            int sum = 0;

            while(number != 0){
                int digit = number % 10;
                if (digit == 0 || digit == 1 || digit == 4 || digit == 6 || digit == 8 || digit == 9) {
                    sum += digit;
                }
                number /= 10;
            }

            System.out.println("Encryption Key (Sum of Non-Prime Digits): " + sum);
        }
    }


