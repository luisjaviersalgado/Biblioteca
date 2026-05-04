package biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SistemaBiblioteca {

    private final Map<String, Material> catalogo;
    private final Map<String, List<String>> listasEspera;
    private final Set<String> miembrosActivos;

    public SistemaBiblioteca() {
        this.catalogo = new HashMap<>();
        this.listasEspera = new HashMap<>();
        this.miembrosActivos = new HashSet<>();
    }

    public void registrarMaterial(Material material) {
        catalogo.put(material.getCodigo(), material);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        if (catalogo.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }

        for (Material material : catalogo.values()) {
            material.mostrarInfo();
        }
    }

    public void agregarEspera(String codigoMaterial, String usuario) {
        listasEspera.putIfAbsent(codigoMaterial, new ArrayList<>());
        listasEspera.get(codigoMaterial).add(usuario);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        List<String> usuarios = listasEspera.get(codigoMaterial);

        if (usuarios == null || usuarios.isEmpty()) {
            return null;
        }

        return usuarios.remove(0);
    }

    public boolean registrarMiembro(String usuario) {
        return miembrosActivos.add(usuario);
    }

    public boolean tieneMembresia(String usuario) {
        return miembrosActivos.contains(usuario);
    }
}