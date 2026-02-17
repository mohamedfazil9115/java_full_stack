package OOPS.inheritance.heirarchial;
class college{
    void welcome(){
        System.err.println("welcome to crescent");
    }
}
class teachers extends college{
    void professor(String name){
        System.err.println("my class advisor is professor "+ name);
    }
}
class students extends college{
    void csestud(){
        System.err.println("i m a cse student at crescent");
    }
}
public class hier {
    public static void main(String[] args) {
        students obj=new students();
        teachers obj1=new teachers();
        obj1.welcome();
        obj.csestud();
        obj1.professor("kabeer");
        
    }
}
