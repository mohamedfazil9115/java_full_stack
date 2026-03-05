// import java.util.*;

// public class Test {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("Enter a string");
//         String input = scanner.nextLine();
//         char ch;
//         String nstr = " ";
//         int len = input.length();
//         for (int i = 0;i<len; i++) {
//             ch = input.charAt(len-i-1);
//             nstr = nstr + ch;
//         }
//         System.out.println("reversed string is " + nstr);
//     }
// }


// public class Test {
//     public static void main(String[] args) {
//         String word = "java is good programing language";
//         int len = word.length();
//         System.out.println(len);
//         char ch;
//         String nstr = " ";
//         for (int i = 0;i<len; i++) {
//             ch = word.charAt(len-i-1);
//             nstr = nstr + ch;
//         }
//         System.out.println("reversed string is " + nstr);
//     }
// }






// package coding_questions;
// import java.util.*;
// public class Test {
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         String input = scan.nextLine();
//         int count = 1;
//         for (int i = 0; i < input.length() - 1; i++) {
//             if ((input.charAt(i) == ' ') && (input.charAt(i + 1) != ' ')) {
//                 count++;
//             }
//         }
//         System.out.println("the no. of words in " + count);
//     }
// }




package coding_questions;
import java.util.*;
public class Test {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        int count = 1;
        String combo="";
        String[] words=new String[25];
        for (int i = 0; i < input.length() - 1; i++) {
            combo+=input.charAt(i);
            if ((input.charAt(i) == ' ') && (input.charAt(i + 1) != ' ')) {
            words[i]=combo;
            System.out.println(words);
            }

        }
        System.out.println("the no. of words in " + count);
        scan.close();
    }
}