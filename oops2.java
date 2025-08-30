class Dog{
    String name;
    int licence_id;

    public void eat(){
        System.out.println(name+" eats!");

    }
    
}
public class oops2 {
    public static void main(String[] args) {
        Dog dog1 = new Dog();
        dog1.name = "pratush";
        dog1.eat();
    }
    
}
