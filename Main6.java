class Emp {
    String ename;
    int sal;
    public Emp(String ename,int sal) { 
        this.ename = ename;
        this.sal =sal;
        
    }
    public Emp(Emp obj) {
        ename ="Mrs." + obj.ename;
        sal = obj.sal + 5000;
    }
    void showData() {
        System.out.println("Emp Name :" + ename);
        System.out.println("Salary:" +sal);
    }
}
public class Main6 {
    public static void main(String[] args) {
        Emp e1 = new Emp("DIVYA",150000);
        e1.showData();
        Emp e2=new Emp(e1);
        e2.showData();
    }
}