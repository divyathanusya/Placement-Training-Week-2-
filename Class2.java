class Dept
{
    private static String msg = "Static msg";
    private String msg1 = "Non Static and Static msg";
    public static class Manager
    {
        public void printMessage()
        {
            System.out.println(msg + " from Manager ");
        }
    }
    public class Emp
    {
        public void display()
        {
            System.out.println(msg + " from Emp ");
            System.out.println(msg1 + " from Emp ");
        }
    }
}
class Class2
{
    public static void main(String args[])
    {
        Dept.Manager m = new Dept.Manager();
        m.printMessage();
        Dept d = new Dept();
        Dept.Emp e = d.new Emp();
        e.display();
    }
}
