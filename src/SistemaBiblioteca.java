import java.util.*;

public class SistemaBiblioteca {

    private Map<String, Material> catalogo;

    private Map<String, List<String>> listaEspera;

    private Set<String> miembros;

    public SistemaBiblioteca() {
        catalogo = new HashMap<>();
        listaEspera = new HashMap<>();
        miembros = new HashSet<>();
    }

    public void registrarMaterial(Material material) {
        catalogo.put(material.getCodigo(), material);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void  mostrarCatalogo() {
        for (Map.Entry<String, Material> entry : catalogo.entrySet()) {
            Material material = entry.getValue();
            material.mostrarInfo();
        }
    }

    public void  agregarEspera(String codigoMaterial, String usuario) {
        listaEspera.putIfAbsent(codigoMaterial, new ArrayList<>());

        listaEspera.get(codigoMaterial).add(usuario);
    }

    public  String siguienteEnEspera(String codigoMaterial) {
        List<String> lista = listaEspera.get(codigoMaterial);

        if(lista == null || lista.isEmpty()) {
            return null;
        }

        return lista.remove(0);
    }

    public boolean registrarMiembro(String usuario) {
        return  miembros.add(usuario);
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }
}
