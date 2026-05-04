package biblioteca;

public class Main {

    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Material libroJava = new Libro(
                "BK-001",
                "Java Básico",
                2024,
                true,
                "Ana Alvarado",
                "ISBN-001"
        );

        Material libroSpring = new Libro(
                "BK-002",
                "Spring Boot Profesional",
                2025,
                true,
                "Carlos Pérez",
                "ISBN-002"
        );

        Material revistaTech = new Revista(
                "RV-001",
                "Tech Monthly",
                2024,
                true,
                10,
                "Tecnología"
        );

        Material revistaScience = new Revista(
                "RV-002",
                "Science Today",
                2023,
                true,
                5,
                "Ciencia"
        );

        sistema.registrarMaterial(libroJava);
        sistema.registrarMaterial(libroSpring);
        sistema.registrarMaterial(revistaTech);
        sistema.registrarMaterial(revistaScience);

        System.out.println("===== CATÁLOGO COMPLETO =====");
        sistema.mostrarCatalogo();

        System.out.println("\n===== BUSCAR MATERIAL EXISTENTE =====");
        Material materialEncontrado = sistema.buscarMaterial("BK-001");

        if (materialEncontrado != null) {
            materialEncontrado.mostrarInfo();
        } else {
            System.out.println("Material no encontrado.");
        }

        System.out.println("\n===== BUSCAR MATERIAL INEXISTENTE =====");
        Material materialInexistente = sistema.buscarMaterial("BK-999");

        if (materialInexistente != null) {
            materialInexistente.mostrarInfo();
        } else {
            System.out.println("Material no encontrado.");
        }

        System.out.println("\n===== LISTA DE ESPERA =====");
        libroJava.setDisponible(false);

        sistema.agregarEspera("BK-001", "Nicolás");
        sistema.agregarEspera("BK-001", "Laura");
        sistema.agregarEspera("BK-001", "Andrés");

        System.out.println("Primer usuario en espera: " + sistema.siguienteEnEspera("BK-001"));
        System.out.println("Segundo usuario en espera: " + sistema.siguienteEnEspera("BK-001"));

        System.out.println("\n===== MEMBRESÍAS =====");
        System.out.println("Registrar Nicolás: " + sistema.registrarMiembro("Nicolás"));
        System.out.println("Registrar Laura: " + sistema.registrarMiembro("Laura"));
        System.out.println("Registrar Andrés: " + sistema.registrarMiembro("Andrés"));
        System.out.println("Registrar Nicolás otra vez: " + sistema.registrarMiembro("Nicolás"));

        System.out.println("¿Nicolás tiene membresía? " + sistema.tieneMembresia("Nicolás"));
        System.out.println("¿Pedro tiene membresía? " + sistema.tieneMembresia("Pedro"));

        System.out.println("\n===== CATÁLOGO FINAL =====");
        sistema.mostrarCatalogo();
    }
}