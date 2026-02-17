import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        String result="";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
        }
        if (str.equals(result)) {
            System.out.println("it is palindrome");
        } else {
            System.out.println("it is not palindrome");
        }
    }
}
