import java.util.Optional;

public class Person {
    private String name;
    private String town;
    private int age;

    public Person(String name, Optional<String> town, Optional<Integer> age) {
        this.name = name;
        this.town = town.orElse("Unknown");
        this.age = age.orElse(0);
    }

    public String getName() {
        return name;
    }

    public String getTown() {
        return town;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Name: "+this.name +". Town: "+this.town+". Age: "+this.age+".";
    }
}
