import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaMascotas sistema = new SistemaMascotas();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE MASCOTAS =====");
            System.out.println("1. Crear mascota");
            System.out.println("2. Mostrar mascotas");
            System.out.println("3. Actualizar mascota");
            System.out.println("4. Eliminar mascota");
            System.out.println("5. Vacunar mascota");
            System.out.println("6. Actualizar vacuna");
            System.out.println("7. Eliminar vacuna");
            System.out.println("8. Mostrar vacunas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            opcion = Integer.parseInt(sc.nextLine());

            try {

                switch (opcion) {

                    case 1:

                        System.out.print("Codigo: ");
                        String codigo = sc.nextLine();

                        System.out.print("Edad: ");
                        int edad = Integer.parseInt(sc.nextLine());

                        System.out.print("Tipo (perro, gato, conejo, otro): ");
                        String tipo = sc.nextLine();

                        Mascota mascota =
                                new Mascota(codigo, edad, tipo);

                        sistema.crear(mascota);

                        System.out.println("Mascota registrada");
                        break;

                    case 2:

                        sistema.leer();
                        break;

                    case 3:

                        System.out.print("Codigo de la mascota: ");
                        codigo = sc.nextLine();

                        System.out.print("Nueva edad: ");
                        edad = Integer.parseInt(sc.nextLine());

                        System.out.print("Nuevo tipo: ");
                        tipo = sc.nextLine();

                        sistema.actualizar(codigo, edad, tipo);

                        System.out.println("Mascota actualizada");
                        break;

                    case 4:

                        System.out.print("Codigo de la mascota: ");
                        codigo = sc.nextLine();

                        sistema.eliminar(codigo);

                        System.out.println("Mascota eliminada");
                        break;

                    case 5:

                        System.out.print("Codigo de la mascota: ");
                        codigo = sc.nextLine();

                        System.out.print("Codigo vacuna: ");
                        String codigoVacuna = sc.nextLine();

                        System.out.print("Nombre vacuna: ");
                        String nombre = sc.nextLine();

                        System.out.print("Dosis: ");
                        int dosis = Integer.parseInt(sc.nextLine());

                        Vacuna vacuna =
                                new Vacuna(codigoVacuna, nombre, dosis);

                        sistema.vacunarMascota(codigo, vacuna);

                        System.out.println("Vacuna registrada");
                        break;

                    case 6:

                        System.out.print("Codigo vacuna: ");
                        codigoVacuna = sc.nextLine();

                        System.out.print("Nuevo nombre: ");
                        nombre = sc.nextLine();

                        System.out.print("Nueva dosis: ");
                        dosis = Integer.parseInt(sc.nextLine());

                        sistema.actualizarVacuna(
                                codigoVacuna,
                                nombre,
                                dosis
                        );

                        System.out.println("Vacuna actualizada");
                        break;

                    case 7:

                        System.out.print("Codigo vacuna: ");
                        codigoVacuna = sc.nextLine();

                        sistema.eliminarVacuna(codigoVacuna);

                        System.out.println("Vacuna eliminada");
                        break;
                    case 8:
                        sistema.leerVacunas();
                        break;

                    case 0:

                        System.out.println("Saliendo...");
                        break;

                    default:

                        System.out.println("Opcion invalida");
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Dato ingresado incorrectamente");
            }

        } while (opcion != 0);

        sc.close();
    }
}