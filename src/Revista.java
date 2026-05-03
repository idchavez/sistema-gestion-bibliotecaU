public class Revista extends Material{

    private int numeroEdicion;
    private String tematica;

    public Revista(String codigo, String titulo, int anioPublicacion, boolean disponible, int numeroEdicion, String tematica) {
        super(codigo, titulo, anioPublicacion, disponible);
        this.numeroEdicion = numeroEdicion;
        this.tematica = tematica;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public String getTematica() {
        return tematica;
    }

    @Override
    String getTipo() {
        return "Revista";
    }
}
