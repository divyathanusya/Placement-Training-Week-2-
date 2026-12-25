class Emp {
    int empno;
    String ename;
    public Emp(){
        System.out.println("FROM DEFAULT CONSTRUCTOR");
    }
    public Emp(int empno, String ename){
        this.empno=empno;
        this.ename=ename;
    }
    void display(){
        System.out.println(empno);
        System.out.println(ename);
    }
}
class Main2 {
    public static void main(String args[]) {
        Emp e = new Emp();
        e = new Emp(101,"DIVYA");
        e.display();
    }
}
