package day5;

public class Student {
    private String name ;

    public int getGrade() {
        return grade;
    }

    private int grade;
    public Student(String name, int grade) {
        this.name=name ;
        this.grade= grade;
    }
    public Student(){}

    public String getName() {
        return name;
    }
    public void setGrade(int grade)
    {
        if (grade>=0&& grade<=100)
        {
            this.grade=grade;
        }
        else
            System.out.println("Grade must be between 0 and 100");
    }
}
