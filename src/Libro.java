public class Libro extends Material{

    private String autor;
    private String ISBN;

    public Libro(String autor, String ISBN, String codigo, String titulo, int anioPublicacion, boolean disponible) {
        super(codigo, titulo, anioPublicacion, disponible);
        this.autor = autor;
        this.ISBN = ISBN;
    }

    public String getAutor() {
        return autor;
    }

    public String getISBN() {
        return ISBN;
    }

    @Override
    String getTipo() {
        return "Libro";
    }
}
