import resources.InvalidLineFormatException;
import resources.TipoError;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class Main {
    // Versión 2.0.0
    static List<Person> validatedPersons = new ArrayList<>();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Select an option");
        int opt;
        validatedPersons = showAndValidate(args[0]);

        do {
            System.out.println("Select an option");
            System.out.println("1.- Filter by age lower than 25");
            System.out.println("2.- Delete those whose name starts with A");
            System.out.println("3.- Search the first person whose town is Madrid");
            System.out.println("4.- Search the first person whose town is Barcelona");
            System.out.println("5.- Exit");
            opt = Integer.parseInt(in.nextLine());
            switch (opt) {
                case 1:
                    Stream<Person> list = filterByAge();
                    list.forEach(System.out::println);
                    break;
                case 2:
                    deleteStartA();
                    break;
                case 3:
                    firstWithTown(filterByAge(), "MADRID");
                    break;
                case 4:
                    firstWithTown(filterByAge(), "BARCELONA");
                    break;

                case 5:
                    System.out.println("Closing program...");
                    break;
                default:
                    System.out.println("Wrong input");
            }
        } while (opt != 5);

    }

    public static List<Person> showAndValidate(String path) {
        List<String> lines;
        int lineNumber = 0;
        int correctas = 0;
        int incorrectas = 0;
        List<Person> persons = new ArrayList<>();
        try {
            lines = Files.readAllLines(Path.of(path));
            for (String line : lines) {
                lineNumber++;
                String[] value = line.split(":");

                try {
                    // entre 1 y 3 divisores
                    if (value.length < 3) {
                        throw new InvalidLineFormatException(lineNumber, TipoError.DIVIDER);
                    }
                    // name no vacío
                    if (value[0].trim().isEmpty()) {
                        throw new InvalidLineFormatException(lineNumber, TipoError.EMPTY);
                    }
                } catch (InvalidLineFormatException ilfe) {
                    incorrectas++;
                    System.out.println(ilfe.getMessage());
                    continue;
                }

                Optional<String> town = (!value[1].trim().isEmpty()) ? Optional.of(value[1].trim()) : Optional.empty();

                persons.add(new Person(value[0], town, Optional.of(Integer.parseInt(value[2]))));
                correctas++;

            }
            System.out.println("Correctas: " + correctas + " | Incorrectas: " + incorrectas);

            for (Person persona : persons) {
                System.out.println(persona.toString());
            }

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }
        return persons;

    }

    public static Stream<Person> filterByAge() {
        return validatedPersons.stream().filter(person -> person.getAge() < 25);

    }

    public static void deleteStartA() {
        validatedPersons = validatedPersons.stream().filter(person -> !person.getName().toUpperCase(Locale.ROOT).startsWith("A")).toList();
        validatedPersons.forEach(System.out::println);
    }


    public static void firstWithTown(Stream<Person> filtered, String town) {
        Optional<Person> p = filtered.filter(person -> person.getTown().toUpperCase(Locale.ROOT).equals(town)).findFirst();
        System.out.println(p.isPresent() ? p.get().toString() : "Not person found.");
    }

}
