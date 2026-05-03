public abstract class Material implements Catalogable {

    private String codigo;
    private String titulo;
    private int anioPublicacion;
    private boolean disponible;

    public Material(String codigo, String titulo, int anioPublicacion, boolean disponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.disponible = disponible;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    abstract String getTipo();

    public void mostrarInfo() {
        String validarEstado = isDisponible() ? "disponible" : "prestado";
        System.out.println(getTipo() + " - " + getTitulo()+ " - " + getAnioPublicacion()+ " - " + validarEstado);
    }
}
