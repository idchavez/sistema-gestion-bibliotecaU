//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Libro l1 = new Libro("Nolan","I-014", "14", "Interstellar", 2014,true);
        l1.mostrarInfo();

        Revista r1 = new Revista("12345","Inception",2010, false, 20, "Ciencia Ficcion");
        r1.mostrarInfo();
    }
}