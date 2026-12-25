import java.util.Scanner;

class Student {
    private String name;
    private int age;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
    class Main7 {
        public static void main(String[] args){
           Scanner sc = new Scanner(System.in);        
        Student[] students = new Student[5];
        for (int i = 0; i < students.length; i++) {
            students[i] = new Student(); 
            System.out.print("Enter name for student " + (i + 1) + ": ");
            String name = sc.nextLine();
            students[i].setName(name);
            System.out.print("Enter age for student " + (i + 1) + ": ");
            int age = sc.nextInt();
            students[i].setAge(age);            
            sc.nextLine(); 
        }
        System.out.println("\n--- Student Details ---");               
        for (int i = 0; i < students.length; i++) {
            System.out.println("Student " + (i + 1) + " -> Name: " + students[i].getName() + ", Age: " + students[i].getAge());
        }
    }
}
