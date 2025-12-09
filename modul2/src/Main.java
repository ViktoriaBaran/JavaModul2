import java.io.*;
import java.util.*;

class Person {
    private String fullName;
    private int age;

    public Person() {
        this.fullName = "Невідомий";
        this.age = 0;
    }

    public Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public void move() {
        System.out.println(fullName + " рухається");
    }

    public void talk() {
        System.out.println(fullName + " говорить");
    }

    @Override
    public String toString() {
        return "ПІБ: " + fullName + ", Вік: " + age;
    }
}

public class Main {
    public static void main(String[] args) {

        Person p1 = new Person();
        Person p2 = new Person("Іван Петренко", 25);

        p1.talk();
        p2.move();

        List<Person> persons = new ArrayList<>();
        persons.add(p1);
        persons.add(p2);

        File file = new File("persons.txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Person p : persons) {
                writer.write(p.toString());
                writer.newLine();
            }
            System.out.println("Інформацію успішно записано у файл!");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}