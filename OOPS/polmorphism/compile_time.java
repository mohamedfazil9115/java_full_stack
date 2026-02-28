package OOPS.polmorphism;
class com{
    void square(int val){
        int result=val*val;
        System.out.println(result);
    }
    void square(float rad){
        float res;
        float pi=3.14f;
        res=pi*rad*rad;
        System.out.println(res);

    }
}
public class compile_time {
    public static void main(String[] args) {
        com c = new com();
        c.square(9);
        c.square(54.0f);
    }
}
