package type_casting;    
public class widening{
    public static void main(String[] args) {
        //typecasting widening 
        int num = 90;
        long num1=num;
        System.out.println(((Object)num).getClass().getSimpleName());
        System.out.println(((Object)num1).getClass().getSimpleName());
        String s = String.valueOf(num1);
        System.out.println(s.getClass().getSimpleName());
    }
}