public interface AccionesCRUD {
    void crear(Mascota mascota);
    void leer();
    void actualizar(String codigo, int edad, String tipo);
    void eliminar(String codigo);

    void vacunarMascota(String codigo, Vacuna vacuna);
    void actualizarVacuna(String codigoVacuna, String nombre, int dosis);
    void eliminarVacuna(String codigoVacuna);
    void leerVacunas();
}
