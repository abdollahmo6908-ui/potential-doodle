import java.util.Scanner;

class Person{
    private String name ;
    private int age ;
    Person(String name , int age){
        this.name = name ;
        this.age = age ;
    }

    @Override
    public String toString() {
        return "your name is :" + name + "your age is : " + age ;
    }
}
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter name of the first person");
        String name = input.next();
        System.out.println("Enter age of the first person");
        int age = input.nextInt();

        System.out.println("Enter name of the second person ");
        String secondName = input.next();
        System.out.println("Enter age of the second person");
        int age2 = input.nextInt();
        Person p1 = new Person(name , age);
        System.out.println(p1);
        Person p2 = new Person(name , age);
        System.out.println(p2);
    }
}