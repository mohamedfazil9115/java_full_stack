public class Swappingnumbers {
    int val1 = 10;
    int val2 = 20;

    public static void main(String[] args) {
        Swappingnumbers obj=new Swappingnumbers();
        int a=obj.val1;
        int b=obj.val2;
        System.out.println("Before swapping:" + "\n" + " a = " + a + "\n" + " b = " + b);
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping:" + "\n" + " a = " + a + "\n" + " b = " + b);
    }

}