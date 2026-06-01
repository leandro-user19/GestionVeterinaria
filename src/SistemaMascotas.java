import java.util.HashSet;
import java.util.HashMap;

public class SistemaMascotas implements AccionesCRUD {
    private HashSet<Mascota> mascotas = new HashSet<>();
    private HashMap<String, Vacuna> vacunas=new HashMap<>();

    @Override
    public void crear(Mascota mascota) {
        for(Mascota m:mascotas){
            if(m.getCodigo().equalsIgnoreCase(mascota.getCodigo())){
                throw new IllegalArgumentException("Codigo repetido");
            }
        }
        mascotas.add(mascota);
    }

    @Override
    public void leer() {
        for(Mascota m:mascotas){
            System.out.println(m);

        }

    }

    @Override
    public void actualizar(String codigo, int edad, String tipo) {
        for (Mascota m:mascotas){
            if(m.getCodigo().equalsIgnoreCase(codigo)){
                m.setEdad(edad);
                m.setTipo(tipo);
                return;
            }
        }
        throw new IllegalArgumentException("Mascota no encontrada");
    }

    @Override
    public void eliminar(String codigo) {
        Mascota eliminar=null;

        for(Mascota m:mascotas){
            if(m.getCodigo().equalsIgnoreCase(codigo)){
                eliminar=m;
                break;
            }
        }
        if(eliminar!=null){
            mascotas.remove(eliminar);
        }else{
            throw new IllegalArgumentException("Mascota no encontrada");
        }

    }

    @Override
    public void vacunarMascota(String codigo, Vacuna vacuna) {
        boolean encontrada=false;

        for (Mascota mascota: mascotas){
            if(mascota.getCodigo().equalsIgnoreCase(codigo)){
                encontrada=true;
                vacunas.put(vacuna.getCodigoVacuna(), vacuna);
                break;
            }
        }
        if(!encontrada){
            throw new IllegalArgumentException("La mascota no existe");
        }
    }

    @Override
    public void actualizarVacuna(String codigoVacuna, String nombre, int dosis) {
        Vacuna vacuna = vacunas.get(codigoVacuna);

        if(vacuna==null){
            throw new IllegalArgumentException("Vacuna no encontrada");
        }
        vacuna.setDosis(dosis);
        vacuna.setNombre(nombre);
    }

    @Override
    public void eliminarVacuna(String codigoVacuna) {
        if(!vacunas.containsKey(codigoVacuna)){
            throw new IllegalArgumentException("Vacuna no encontrada");

        }
        vacunas.remove(codigoVacuna);
    }

    public void leerVacunas(){

        for(Vacuna vacuna : vacunas.values()){
            System.out.println(vacuna);
        }
    }

}


