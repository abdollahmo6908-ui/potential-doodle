import java.util.Scanner;

class Dog{
    private String name ;
    private String breed ;
    Dog(){
        this.name = "unknown" ;
        this.breed="empty" ;
    }
    void setName(String name){
        this.name = name ;
    }
    void setBreed(String breed){
        this.breed=breed ;
    }
    String getName(){
        return name;
    }
    String getBreed(){
        return breed ;
    }
    public String toString(){
        return "name : " + name + "   |   breed is :" + breed ;
    }
}

public class SecondTask {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter name of the first dog");
        String name = input.next();
        System.out.println("Enter breed of the first dog");
        String breed = input.next();
        System.out.println("Enter name of the second dog");
        String name2 = input.next();
        System.out.println("Enter breed of the second dog");
        String breed2 = input.next();
        Dog d1 = new Dog();
        Dog d2 = new Dog();
        d1.setName(name);
        d1.setBreed(breed);
        System.out.println(d1);
        d2.setName(name2);
        d2.setBreed(breed2);
        System.out.println(d2);
    }
}
