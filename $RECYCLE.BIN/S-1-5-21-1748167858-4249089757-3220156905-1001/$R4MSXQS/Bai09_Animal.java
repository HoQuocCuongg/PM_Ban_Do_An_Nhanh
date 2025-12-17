
abstract class Animal {
    protected String name;
    public Animal(String name){ this.name = name; }
    public abstract void sound();
    public void info(){ System.out.print(name + ": "); sound(); }
}

class Dog extends Animal {
    public Dog(String name){ super(name); }
    public void sound(){ System.out.println("Gau gau"); }
}

class Cat extends Animal {
    public Cat(String name){ super(name); }
    public void sound(){ System.out.println("Meo meo"); }
}

class Cow extends Animal {
    public Cow(String name){ super(name); }
    public void sound(){ System.out.println("Be be"); }
}

public class Bai09_Animal {
    public static void main(String[] args){
        Animal[] arr = { new Dog("Cho"), new Cat("Meo"), new Cow("Bo") };
        for(Animal a: arr) a.info();
    }
}
