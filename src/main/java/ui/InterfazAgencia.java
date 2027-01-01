package ui;

import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;
import javax.swing.*;

public class InterfazAgencia {
    private final GestorEntidades gestorEntidades;

    public InterfazAgencia(GestorEntidades gestorEntidades) {
        this.gestorEntidades = gestorEntidades;
    }

    public void iniciar() {
        String[] opciones = {"Registrar guía", "Registrar vehículo", "Registrar colaborador",
                "Mostrar entidades", "Salir"};
        while (true) {
            int opcion = JOptionPane.showOptionDialog(null, "Llanquihue Tour", "Gestión de agencia",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
            if (opcion < 0 || opcion == 4) return;
            try {
                switch (opcion) {
                    case 0 -> registrarGuia();
                    case 1 -> registrarVehiculo();
                    case 2 -> registrarColaborador();
                    case 3 -> mostrar();
                    default -> { }
                }
            } catch (Cancelado e) {
                // Cancelar cualquier campo no registra datos parciales.
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private String pedirTexto(String etiqueta) {
        String valor = JOptionPane.showInputDialog(etiqueta);
        if (valor == null) throw new Cancelado();
        if (valor.isBlank()) throw new IllegalArgumentException(etiqueta + " no puede estar vacío.");
        return valor.trim();
    }

    private int pedirEntero(String etiqueta, int minimo) {
        try {
            int numero = Integer.parseInt(pedirTexto(etiqueta));
            if (numero < minimo) throw new NumberFormatException();
            return numero;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(etiqueta + ": ingrese un entero de al menos " + minimo + ".");
        }
    }

    private void registrarGuia() {
        String nombre = pedirTexto("Nombre");
        String rut = pedirTexto("RUT o identificador de demo");
        String especialidad = pedirTexto("Especialidad");
        int experiencia = pedirEntero("Años de experiencia", 0);
        gestorEntidades.agregarEntidad(new GuiaTuristico(nombre, rut, especialidad, experiencia));
    }

    private void registrarVehiculo() {
        String patente = pedirTexto("Patente o código de demo");
        String modelo = pedirTexto("Modelo");
        int capacidad = pedirEntero("Capacidad de pasajeros", 1);
        gestorEntidades.agregarEntidad(new Vehiculo(patente, modelo, capacidad));
    }

    private void registrarColaborador() {
        String nombre = pedirTexto("Nombre");
        String rut = pedirTexto("RUT o identificador de demo");
        String empresa = pedirTexto("Empresa");
        gestorEntidades.agregarEntidad(new ColaboradorExterno(nombre, rut, empresa));
    }

    private void mostrar() {
        var resumenes = gestorEntidades.resumirEntidades();
        JTextArea area = new JTextArea(resumenes.isEmpty() ? "No hay entidades registradas."
                : String.join("\n\n", resumenes), 12, 50);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JOptionPane.showMessageDialog(null, new JScrollPane(area), "Entidades registradas",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static class Cancelado extends RuntimeException { }
}
