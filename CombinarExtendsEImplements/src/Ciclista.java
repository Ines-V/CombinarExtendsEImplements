public class Ciclista extends Deportista implements Exportable {
    private double kilometros;

    // Constructor
    public Ciclista(String nombre, double kilometros) {
        super(nombre);
        setKilometros(kilometros);
    }

    // Getter y Setter
    public double getKilometros() {
        return kilometros;
    }

    public void setKilometros(double kilometros) {
        if (kilometros < 0) {
            throw new IllegalArgumentException("Los kilómetros no pueden ser negativos: " + kilometros);
        }
        this.kilometros = kilometros;
    }

    @Override
    public double calcularPuntuacion() {
        return kilometros / 10.0;
    }

    @Override
    public String exportar() {
        return nombre+";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return "Ciclista{nombre='" + nombre + "', kilometros=" + kilometros + ", puntuacion=" + calcularPuntuacion() + "}";
    }
}
