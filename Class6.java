class Emp 
{
    public void displayEmp() 
    {
        System.out.println("From Emp");
    }
}

class Manager extends Emp 
{
    public void displayMan() 
    {
        System.out.println("From Manager");
    }
}
class Client extends Manager 
{
    public void displayClient() 
    {
        System.out.println("Client Address");
    }
}

class Class7 
{
    public static void main(String args[]) 
    {
        Client c = new Client();
        c.displayEmp();
        c.displayMan();
        c.displayClient();
    }
}
