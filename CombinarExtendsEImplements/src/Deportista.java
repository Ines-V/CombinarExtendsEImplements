public abstract class Deportista {
    protected String nombre;

    //Constructor
    public Deportista(String nombre) {
        this.nombre = nombre;
    }

    //Getter y Setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Metodo abstracto double
    public abstract double calcularPuntuacion();

    //toString()
    @Override
    public String toString() {
        return "Deportista{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
