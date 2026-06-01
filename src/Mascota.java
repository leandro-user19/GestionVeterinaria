public class Mascota {
    private String codigo;
    private int edad;
    private String tipo;

    public Mascota(String codigo, int edad, String tipo) {
        setCodigo(codigo);
        setEdad(edad);
        setTipo(tipo);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede esta vacio");
        }
            this.codigo = codigo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad<0||edad>20){
            throw new IllegalArgumentException("Edad invalida");
        }
            this.edad = edad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if(tipo==null){
            throw new IllegalArgumentException("El tipo no puede ser nulo");
        }
        if(tipo.equalsIgnoreCase("perro")||tipo.equalsIgnoreCase("gato")||tipo.equalsIgnoreCase("conejo")||tipo.equalsIgnoreCase("otro")){
            this.tipo = tipo;
        }else{
            throw new IllegalArgumentException("Ingreso no valido");
        }
    }

    @Override
    public boolean equals(Object obj) {

        if(this == obj) {
            return true;
        }

        if(obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Mascota mascota = (Mascota) obj;

        return codigo.equalsIgnoreCase(mascota.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "codigo='" + codigo + '\'' +
                ", edad=" + edad +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
