package day5;

public class car extends  vehicle{
    String name;
    String color;
    int model ;

    public car(String name ,String color , int model) {

        this.name = name;
        this.color=color;
        this.model = model;
    }

    public void honk ()
    {
        System.out.println("Car is honking ");
    }

}
