public class Vacuna {
    private String codigoVacuna;
    private String nombre;
    private int dosis;


    public Vacuna(String codigoVacuna, String nombre, int dosis) {
        this.codigoVacuna = codigoVacuna;
        this.nombre = nombre;
        this.dosis = dosis;
    }

    public String getCodigoVacuna() {
        return codigoVacuna;
    }

    public void setCodigoVacuna(String codigoVacuna) {
        this.codigoVacuna = codigoVacuna;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDosis() {
        return dosis;
    }

    public void setDosis(int dosis) {
        this.dosis = dosis;
    }

    @Override
    public String toString() {
        return "Vacuna{" +
                "codigoVacuna='" + codigoVacuna + '\'' +
                ", nombre='" + nombre + '\'' +
                ", dosis=" + dosis +
                '}';
    }
}
