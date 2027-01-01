package data;

import model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorEntidadesTest {
    @Test void resumeObjetosDeDiferentesJerarquiasPorInterfazComun() {
        var gestor = new GestorEntidades();
        gestor.agregarEntidad(new GuiaTuristico("Guía Demo", "DEMO-1", "Montaña", 3));
        gestor.agregarEntidad(new Vehiculo("DEMO-2", "Minibús", 12));
        gestor.agregarEntidad(new ColaboradorExterno("Colaborador Demo", "DEMO-3", "Agencia"));
        var resumenes = gestor.resumirEntidades();
        assertEquals(3, resumenes.size());
        assertTrue(resumenes.get(0).contains("Guía"));
        assertTrue(resumenes.get(1).contains("Minibús"));
        assertTrue(resumenes.get(2).contains("Agencia"));
    }
    @Test void listaVaciaYRechazoDeNulos() {
        var gestor = new GestorEntidades();
        assertTrue(gestor.resumirEntidades().isEmpty());
        assertThrows(NullPointerException.class, () -> gestor.agregarEntidad(null));
    }
}
