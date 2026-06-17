package day5;

public class Main {


        static void main(String[] args) {
                person person = new person();
                person p = new person("Riham", 26, 'F');
                person.printData();
                p.printData();

                BankAccount bankAccount = new BankAccount(1000);
                System.out.println(bankAccount.getBalance());
                bankAccount.deposit(7000);
                System.out.println(bankAccount.getBalance());

                car car = new car("kia", "Black", 2026);

                car.honk();

                System.out.println(car.name);
                System.out.println(car.color);
                System.out.println(car.model);

                Bike bike = new Bike();
                bike.ringBell();



                Student student = new Student("Riham", 77);
                System.out.println(student.getGrade());
                System.out.println(student.getName());
                student.setGrade(88);
                System.out.println(student.getGrade());
//Circle c= new Circle();
//c.draw();
//Square s= new Square();
//s.draw();
//Triangle t=new Triangle();
//t.draw();
Shape[]shapes={new Circle(), new Square(), new Triangle()};
                //Shape s1= new Shape();
for (int i=0;i<shapes.length;i++)
{
        shapes[i].draw();
}

        }
}
