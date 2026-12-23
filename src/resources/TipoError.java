package resources;

public enum TipoError {
    EMPTY("El campo NAME es obligatorio"),
    DIVIDER("No tiene los campos apropiadamente separados mediante :");

    private final String descripcion;

    TipoError(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
