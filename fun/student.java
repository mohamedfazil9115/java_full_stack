package fun;
class students{
    private String name;
    private int marks;
    private int rollno;
    void setname(String name){
        this.name=name;
    }
    void setrollno(int rollno){
        this.rollno=rollno;
    }
    void setmarks(int marks){
        if(marks>0 && marks<100){
            this.marks=marks;
        }
        else{
            System.out.println("invalid input");
        }
    }
    String getname(){
        return name;
    }
    int getrollno(){
        return rollno;
    }
    int getmarks(int marks){
        return marks;
    }
}
public class student {
    public static void main(String[] args) {
        students s= new students();
        s.setname("fazil");
        s.setrollno(230036);
        s.setmarks(65);
    }
    
}