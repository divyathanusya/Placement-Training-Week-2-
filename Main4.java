class Emp{
    String ename;
    int eno;
    public Emp(){
        this(1001,"DIVYA");
        System.out.println("FROM DEFAULT CONSTRUCTOR");
    }
     public Emp(int eno,String ename){
        this(20000000);
        System.out.println("EMPLOYEE NO:" + eno);
        System.out.println("EMPLOYEE NAME:" + ename);
        
    }public Emp(int sal) {
        
         System.out.println("SALARY:" + sal);
    }
}
class Main4{
    public static void main(String[] args) {
        Emp e = new Emp();
        
    }
}