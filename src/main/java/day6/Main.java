package day6;

public class Main {

    static void main(String[] args) {
        Animal []a =  {new Dog(), new Cat(), new Cow() };
        for (int i=0; i< a.length; i++)
        {
            a[i].makeSound();
        }
    }
}
