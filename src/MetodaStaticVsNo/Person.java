package MetodaStaticVsNo;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private String name;
    private Integer age;
    private static List<Person> personList = new ArrayList<>();

    public Person(Integer age, String name) {
        this.age = age;
        this.name = name;
        personList.add(this);
    }

    public Integer getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public static List<Person> getPersonList() {
        return personList;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
