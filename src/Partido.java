public class Partido {
    private final String nombre;
    private Integer porcentaje;

    public Partido (String nombre) {
        this.nombre = nombre;
        this.porcentaje = null;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Integer porcentaje){
        this.porcentaje = porcentaje;
    }

    @Override
    public String toString() {
        return "Partido: " + nombre + " | " + "Porcentaje: " + porcentaje;
    }
}
