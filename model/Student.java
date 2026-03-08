package model;

public class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", course='" + course + '\'' +
                '}';
    }
}

//🎯 Step 1: What we learned here in the model class:
//        Important Java concepts:
//        Class
//        Object model
//        Encapsulation
//        Constructor
//        Getter methods
//        toString()


//🚀 Step 2: creating the brain of the program: Service layer
//   StudentService.java
//
//        There we will implement:
//
//        addStudent()
//        removeStudent()
//        searchStudent()
//        displayStudents()
//
//        And we will use:
//
//        HashMap<Integer, Student>
//
