import resources.InvalidLineFormatException;
import resources.TipoError;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    // Versión 0.1.1
    static List<Person> validatedPersons = new ArrayList<>();
    public static void main(String[] args) {

        validatedPersons= showAndValidate(args[0]);

    }

    public static List<Person> showAndValidate(String path) {
        List<String> lines = null;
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

                Optional<String> town = (value.length > 1 && !value[1].trim().isEmpty())
                        ? Optional.of(value[1].trim())
                        : Optional.empty();

                persons.add(new Person(value[0], town, Optional.of(Integer.parseInt(value[2]))));
                correctas++;

            }
            System.out.println("Correctas: " + correctas + " | Incorrectas: " + incorrectas);

            for (Person persona : persons) {
                System.out.println(persona.toString());
            }

        } catch (IOException e ) {

            e.getMessage();

        }
        return persons;

    }
}
