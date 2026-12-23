package resources;

public class InvalidLineFormatException extends RuntimeException {
    public InvalidLineFormatException(int line, TipoError mensaje) {
        super("Ha habido un error en la línea: "+ line +"\n" +
                "Razón: " + mensaje.getDescripcion());

    }
}
