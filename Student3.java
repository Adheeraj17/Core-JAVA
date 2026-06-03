//single inheritance using constructors
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

class Student3 extends Person {
    int rollNo;

    Student3(String name, int age, int rollNo) 
	{
        super(name, age);
        this.rollNo = rollNo;
    }

    void displayStudent() 
	{
        displayPerson();
        System.out.println("Roll No : " + rollNo);
    }

    public static void main(String[] args) 
	{
        Student3 s = new Student3("Ravi", 20, 101);
        s.displayStudent();
    }
}