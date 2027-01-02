package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.HashSet;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

@EnabledIfEnvironmentVariable(named = "TOUR_GUI_TEST", matches = "true")
class InterfazTest {
    @Test @Timeout(30)
    void abreMenuYResumenYPermiteSalir() throws Exception {
        assertFalse(GraphicsEnvironment.isHeadless());
        GestorEntidades gestor = new GestorEntidades();
        gestor.agregarEntidad(new GuiaTuristico("Guía Demo", "DEMO-GUIA", "Montaña", 3));
        CompletableFuture<Void> terminado = new CompletableFuture<>();
        SwingUtilities.invokeLater(() -> {
            try {
                new InterfazAgencia(gestor).iniciar();
                terminado.complete(null);
            } catch (Throwable e) {
                terminado.completeExceptionally(e);
            }
        });
        try {
            JDialog menu = esperar("Gestión de agencia");
            capturar(menu, "menu");
            pulsar(menu, "Mostrar entidades");
            JDialog resumen = esperar("Entidades registradas");
            capturar(resumen, "resumen");
            SwingUtilities.invokeLater(resumen::dispose);
            menu = esperar("Gestión de agencia");
            pulsar(menu, "Salir");
            terminado.get(5, TimeUnit.SECONDS);
        } finally {
            SwingUtilities.invokeAndWait(() -> {
                for (Window w : Window.getWindows()) w.dispose();
            });
        }
    }

    private static JDialog esperar(String titulo) throws Exception {
        long limite = System.nanoTime() + TimeUnit.SECONDS.toNanos(7);
        while (System.nanoTime() < limite) {
            AtomicReference<JDialog> ref = new AtomicReference<>();
            SwingUtilities.invokeAndWait(() -> {
                for (Window w : Window.getWindows()) {
                    if (w instanceof JDialog d && d.isShowing() && titulo.equals(d.getTitle())) ref.set(d);
                }
            });
            if (ref.get() != null) return ref.get();
            Thread.sleep(50);
        }
        throw new AssertionError("No se abrió: " + titulo);
    }

    private static void pulsar(Container contenedor, String texto) throws Exception {
        AtomicReference<JButton> ref = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> ref.set(buscar(contenedor, texto)));
        assertNotNull(ref.get(), "Botón " + texto);
        SwingUtilities.invokeLater(ref.get()::doClick);
    }

    private static JButton buscar(Container c, String texto) {
        for (Component comp : c.getComponents()) {
            if (comp instanceof JButton b && texto.equals(b.getText())) return b;
            if (comp instanceof Container sub) {
                JButton encontrado = buscar(sub, texto);
                if (encontrado != null) return encontrado;
            }
        }
        return null;
    }

    private static void capturar(Window w, String nombre) throws Exception {
        AtomicReference<Rectangle> ref = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> ref.set(w.getBounds()));
        Robot robot = new Robot();
        robot.waitForIdle();
        robot.delay(200);
        var imagen = robot.createScreenCapture(ref.get());
        HashSet<Integer> colores = new HashSet<>();
        for (int y = 0; y < imagen.getHeight(); y += 5) {
            for (int x = 0; x < imagen.getWidth(); x += 5) colores.add(imagen.getRGB(x, y));
        }
        assertTrue(colores.size() > 5, "Diálogo vacío");
        Path ruta = Path.of("target", "gui-capturas", nombre + ".png");
        Files.createDirectories(ruta.getParent());
        assertTrue(ImageIO.write(imagen, "png", ruta.toFile()));
        System.out.println("GUI_OK: " + nombre);
    }
}
