package data;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.StringReader;
import static org.junit.jupiter.api.Assertions.*;

class GestorDatosTest {
    private final GestorDatos gestor = new GestorDatos();

    @Test void cargaCatalogoIncluido() throws IOException {
        var tours = gestor.cargarCatalogo();
        assertEquals(6, tours.size());
        assertEquals(2, gestor.buscarPorTipo(tours, " lacustre ").size());
        assertEquals(1, gestor.buscarPorNombre(tours, "ruta gastronómica").size());
        assertEquals(4, tours.stream().filter(t -> t.getPrecio() > 20000).count());
    }
    @Test void aceptaUtf8YLineasVacias() throws IOException {
        var tours = gestor.leerTours(new StringReader("\n Ruta gastronómica ; Cultural ; 1000\n"));
        assertEquals("Ruta gastronómica", tours.getFirst().getNombre());
        assertEquals(1000, tours.getFirst().getPrecio());
    }
    @Test void rechazaColumnasFaltantes() {
        assertThrows(IOException.class, () -> gestor.leerTours(new StringReader("Ruta;1000")));
    }
    @Test void rechazaPrecioNegativoONoNumerico() {
        assertThrows(IOException.class, () -> gestor.leerTours(new StringReader("Ruta;Tipo;-1")));
        assertThrows(IOException.class, () -> gestor.leerTours(new StringReader("Ruta;Tipo;abc")));
    }
    @Test void noOcultaArchivoAusente() {
        assertThrows(IOException.class, () -> gestor.cargarTours("no-existe-tour-123456.txt"));
    }
}
