//single inheritance
class Person
{
    private String name;
    private int age;
    public void pgetdata(String n,int a)
    {
        name=n;
        age=a;
    }
    void pdisp()
    {
        System.out.println("Person Name: " + name);
        System.out.println("Person Age: " + age);
    }
}


class Student2 extends Person
{
    private int rollNo;
    private String branch;
    public void sgetdata(String n,int a,int r,String b)
    {
        pgetdata(n,a);
        rollNo=r;
        branch=b;
    }
    void sdisp()
    {
        pdisp();
        System.out.println("Student Roll Number: " + rollNo);
        System.out.println("Student Branch: " + branch);
    }
}


public class Main
{
    public static void main(String[] args)
    {
        Student2 s = new Student2();
        s.pgetdata("Ravi",19);
        s.pdisp();
        s.sgetdata("Ravi",19,72,"CSE");
        s.sdisp();
        
    }
}