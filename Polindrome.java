//check the number is palindrome or not
import java.util.Scanner;
public class Polindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0;
        int temp = num;
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        if (temp == rev) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
        sc.close();
    }
}
