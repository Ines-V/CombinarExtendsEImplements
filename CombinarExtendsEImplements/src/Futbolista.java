public class Futbolista extends Deportista implements Comparable<Futbolista>, Exportable{
    private int goles;

    // Constructor
    public Futbolista(String nombre, int goles) {
        super(nombre);
        setGoles(goles);
    }

    // Getter y Setter
    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        if (goles < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos: " + goles);
        }
        this.goles = goles;
    }

    @Override
    public double calcularPuntuacion() {
        return goles * 3.0;
    }

    @Override
    public int compareTo(Futbolista otro) {
        return Integer.compare(otro.goles, this.goles);
    }

    @Override
    public String exportar() {
        return nombre+";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return "Futbolista{nombre='" + nombre + "', goles=" + goles + ", puntuacion=" + calcularPuntuacion() + "}";
    }
}
