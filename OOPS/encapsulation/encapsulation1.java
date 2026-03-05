class employee {
    private String name;
    private double salary;
    void getname(String name){
        this.name=name;
    }
    String setname(){
        return name;
    }
    void getsalary(double salary){
        this.salary=salary;
    }
    double setsalary(){
        return salary;
    }


    void printdetails(){
        System.out.println("this is employee details");
        System.out.println("your name is "+setname()+"\n"+"your salary "+setsalary());
    }

}
public class encapsulation1 {
public static void main(String[] args) {
    employee obj = new employee();
    obj.getname("fazil");
    obj.getsalary(450000.90);
    obj.printdetails();
}    
}
