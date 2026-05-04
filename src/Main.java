//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Libro l1 = new Libro("Nolan","I-014", "14", "Interstellar", 2014,true);
//        l1.mostrarInfo();
//
//        Revista r1 = new Revista("12345","Inception",2010, false, 20, "Ciencia Ficcion");
//        r1.mostrarInfo();

        SistemaBiblioteca sistema =new SistemaBiblioteca();

        Material libro1 = new Libro("Autor 1", "L1", "208", "Clean Code", 2008, true);

        Material libro2 = new Libro("Autor 2", "L2", "205", "Clean Code 2", 2005, false);

        Material revista1 = new Revista("R1", "Microservicios", 2015, true, 1, "Tecnologia");

        Material revista2 = new Revista("R2", "Microservicios 2", 2018, true, 2, "Tecnologia");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        System.out.println("*********************************");
        Material buscar = sistema.buscarMaterial("208");
        if (buscar != null) {
            buscar.mostrarInfo();
        }

        System.out.println("**********************************");
        Material noExiste = sistema.buscarMaterial("123");
        if (noExiste == null) {
            System.out.println("Material no encontrado");
        }

        System.out.println("*************************");

        sistema.agregarEspera("208", "Juan");
        sistema.agregarEspera("208", "Ana");
        sistema.agregarEspera("208", "Pedro");

        System.out.println("Siguiente: " + sistema.siguienteEnEspera("208"));
        System.out.println("Siguiente: " + sistema.siguienteEnEspera("208"));

        System.out.println("**********************");

        System.out.println(sistema.registrarMiembro("Juan"));
        System.out.println(sistema.registrarMiembro("Ana"));
        System.out.println(sistema.registrarMiembro("Pedro"));
        System.out.println(sistema.registrarMiembro("Juan"));

        System.out.println("¿Juan tiene membresia? " + sistema.tieneMembresia("Juan"));
        System.out.println("¿Luis tiene membresia? " + sistema.tieneMembresia("Luis"));

        System.out.println("***** Catálogo completo ****");
        sistema.mostrarCatalogo();

    }
}