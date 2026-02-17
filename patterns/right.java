import java.util.*;
public class right{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size:");
        int n=sc.nextInt();
        System.out.println("");
        for(int i=1;i<=n;i++){
            for (int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println('\n');
        }
    }
}