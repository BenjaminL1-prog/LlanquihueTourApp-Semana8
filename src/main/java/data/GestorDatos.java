package data;

import model.Tour;
import model.Proveedor;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestorDatos {
    /** Carga el catálogo incluido en el classpath Maven/JAR, sin depender del directorio actual. */
    public ArrayList<Tour> cargarCatalogo() throws IOException {
        InputStream recurso = GestorDatos.class.getResourceAsStream("/tours.txt");
        if (recurso == null) throw new FileNotFoundException("No se encuentra tours.txt.");
        try (Reader reader = new InputStreamReader(recurso, StandardCharsets.UTF_8)) {
            return leerTours(reader);
        }
    }

    public ArrayList<Tour> cargarTours(String rutaArchivo) throws IOException {
        try (Reader reader = Files.newBufferedReader(Path.of(rutaArchivo), StandardCharsets.UTF_8)) {
            return leerTours(reader);
        }
    }

    /** Cada fila debe contener nombre;tipo;precio entero no negativo. */
    public ArrayList<Tour> leerTours(Reader reader) throws IOException {
        ArrayList<Tour> tours = new ArrayList<>();
        BufferedReader br = new BufferedReader(reader);
        String linea;
        int numero = 0;
        while ((linea = br.readLine()) != null) {
            numero++;
            if (linea.isBlank()) continue;
            String[] datos = linea.split(";", -1);
            if (datos.length != 3 || datos[0].isBlank() || datos[1].isBlank()) {
                throw new IOException("Formato inválido en fila " + numero);
            }
            try {
                int precio = Integer.parseInt(datos[2].trim());
                if (precio < 0) throw new NumberFormatException();
                tours.add(new Tour(datos[0].trim(), datos[1].trim(), precio,
                        new Proveedor("Proveedor ficticio", "Sin teléfono de demostración")));
            } catch (NumberFormatException e) {
                throw new IOException("Precio inválido en fila " + numero, e);
            }
        }
        return tours;
    }

    public List<Tour> buscarPorTipo(List<Tour> tours, String tipo) {
        return tours.stream().filter(t -> t.getTipo().equalsIgnoreCase(tipo.trim())).toList();
    }

    public List<Tour> buscarPorNombre(List<Tour> tours, String nombre) {
        return tours.stream().filter(t -> t.getNombre().equalsIgnoreCase(nombre.trim())).toList();
    }
}
