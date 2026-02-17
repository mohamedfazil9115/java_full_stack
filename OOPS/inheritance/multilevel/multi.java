package OOPS.inheritance.multilevel;

class car {
    String drive() {
        return "the car drives on road";
    }
}

class engine extends car{
    void corborator() {
        System.out.println("the engine pushes waste through corborator");
    }
}

class oil extends engine{
    void bharat() {
        System.out.println("the engine uses bharath oil");
    }

}

public class multi {
    public static void main(String[] args) {
        oil obj = new oil();
        String res=obj.drive();
        System.out.println(res);
        obj.corborator();
        obj.bharat();
    }
}
