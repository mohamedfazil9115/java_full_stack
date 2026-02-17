public class Variables { // parent class

  int global = 20; // global variable

  public static void main(String[] args) { // main method //local variable
    System.out.println("hello world");
    Variables obj = new Variables();
    System.out.println(obj.global);
    obj.method1();
  }

  public void method1() {
    int local = 10;
    System.out.println(local);
  }
  
}
// variable types:
// global or instance variable - declared outside of method but inside parent
// class
// local variable - declared inside method
// static variable -declared in method with static keyword advnatage it can be
// called without creating an object
// final variable - declared with final keyword, value cannot be changed once
// assigned