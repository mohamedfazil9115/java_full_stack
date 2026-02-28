// import java.util.*;

// public class day3 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter string");
//         String input = sc.next();
//         int len=input.length()-1;
//         int count=0;
//         String hello="";
//         for(int i=0;i<=len;i++){
//             char letter = input.charAt(i);
//             for(int j=0;j<=len;j++){
//                 char letter2 = input.charAt(j);
//                 if letter in hello{
//                     continue;
//                 }
//                 else if (letter==letter2){
//                     count+=1;
//                     String he= String.valueOf(count);
//                     hello += letter + he;
//                 }
//                 else{
//                     count=1;
//                 }
//             }
//         }
//         System.out.println(hello);
//     }

// }






import java.util.*;

public class day3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter string");

        String input = sc.next();
        int len = input.length();
        String hello = "";

        for(int i = 0; i < len; i++){

            char letter = input.charAt(i);

            // skip if already counted
            if(hello.indexOf(letter) != -1){
                continue;
            }

            int count = 0;

            for(int j = 0; j < len; j++){
                if(letter == input.charAt(j)){
                    count++;
                }
            }

            hello += letter + "" + count;
        }

        System.out.println(hello);
    }
}
