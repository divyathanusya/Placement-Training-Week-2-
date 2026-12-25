import pack1.D;
class A {
  int def1=100;
  private int pri1=100;
  protected int pro1=100;
  public int pub1=100;
  void displayA() {
    System.out.println("Default : " + def1);
    System.out.println("Private : " + pri1);
    System.out.println("Protected : " + pro1);
    System.out.println("Public : " + pub1);
  }
}
class B extends A{
    void displayB() {
    System.out.println("Default : " + def1);
    // System.out.println("Private : " + pri1);m //
    System.out.println("Protected : " + pro1);
    System.out.println("Public : " + pub1);
  }}
  class C {
    void displayC() {
        A obja = new A();
    System.out.println("Default : " + obja.def1);
    // System.out.println("Private : " + pri1);m //
    System.out.println("Protected : " + obja.pro1);
    System.out.println("Public : " + obja.pub1);
  }
}
class E extends D {
void displayE() {
    //System.out.println("Default : " + def2);
    // System.out.println("Private : " + pri2);m //
    System.out.println("Protected : " + pro2);
    System.out.println("Public : " + pub2);
  }}
class F{
    void displayF() {
        D objd = new D();
    //System.out.println("Default : " + obja.def1);
    // System.out.println("Private : " + pri1);m //
    //System.out.println("Protected : " + obja.pro1);
    System.out.println("Public : " + obja.pub1);
  }
}
class Main {
  public static void main(String args[]) {
    System.out.println("-------A CLASS--------------");      
    A a=new A();
    a.displayA();
    System.out.println("-------B CLASS--------------");  
    B b=new B();
    b.displayB();
    System.out.println("-------C CLASS--------------");  
    C c=new C();
    c.displayC();
     System.out.println("-------E CLASS--------------");  
    E e=new E();
    e.displayE();
     System.out.println("-------F CLASS--------------");  
    F f=new F();
    f.displayF();
  }
}
