package ui;

import data.GestorDatos;
import data.GestorEntidades;
import data.GestorServicios;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Tour;
import model.Vehiculo;
import javax.swing.SwingUtilities;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        GestorDatos gestor = new GestorDatos();
        List<Tour> tours = gestor.cargarCatalogo();
        System.out.println("=== TODOS LOS TOURS ===");
        tours.forEach(System.out::println);
        System.out.println("=== TOURS SOBRE $20.000 ===");
        tours.stream().filter(t -> t.getPrecio() > 20000).forEach(System.out::println);
        System.out.println("=== TOURS LACUSTRES ===");
        gestor.buscarPorTipo(tours, "Lacustre").forEach(System.out::println);
        System.out.println("=== SERVICIOS TURÍSTICOS ===");
        new GestorServicios().mostrarServicios();
        if (List.of(args).contains("--catalogo")) return;
        GestorEntidades entidades = new GestorEntidades();
        entidades.agregarEntidad(new GuiaTuristico("Guía Demo", "DEMO-GUIA", "Turismo de montaña", 8));
        entidades.agregarEntidad(new Vehiculo("DEMO-VEHICULO", "Minibús ficticio", 18));
        entidades.agregarEntidad(new ColaboradorExterno("Colaborador Demo", "DEMO-COLAB", "Empresa ficticia"));
        SwingUtilities.invokeLater(() -> new InterfazAgencia(entidades).iniciar());
    }
}
