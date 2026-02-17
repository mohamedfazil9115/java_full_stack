import java.util.*;

public class plaindrome_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int num1 = num;
        int reverse = 0;
        while (num1 != 0) {
            int digit = num1 % 10;
            reverse = reverse * 10 + digit;
            num1 = num1 / 10;
        }
        if (reverse == num) {
            System.out.println("PALINDROME");
        } else {
            System.out.println("not an palindrome");
        }
    }

}
