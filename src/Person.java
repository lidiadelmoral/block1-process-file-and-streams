import java.util.Optional;

public class Person {
    public String name;
    public Optional<String> town;
    public Optional<Integer> age;

    public Person(String name, Optional<String> town, Optional<Integer> age) {
        this.name = name;
        this.town = town;
        this.age = age.orElse(0).describeConstable();
    }


    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", town=" + town.orElse(null) +
                ", age=" + age.get() +
                '}';
    }
}
