//default,argumnted constructor,constructor overloading
class Student1 
{
    String name;
    int age;
    Student1() 
	{
        name = "Unknown";
        age = 0;
    }
    Student1(String n, int a) 
	{
        name = n;
        age = a;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) 
	{
        Student1 s1 = new Student1(); 
        Student1 s2 = new Student1("Dheeru", 21); 
        System.out.println("Student 1:");
        s1.display();
        System.out.println("\nStudent 2:");
        s2.display();
    }
}