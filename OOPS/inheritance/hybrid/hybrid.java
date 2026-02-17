package OOPS.inheritance.hybrid;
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
class csedept extends students{
    void count(){
        System.out.println("cse has 120 students");
    }
}
public class hybrid {
    public static void main(String[] args) {
        csedept obj=new csedept();
        teachers obj1=new teachers();
        obj1.welcome();
        obj.csestud();
        obj1.professor("kabeer");
        obj.count();
    }
    
}
