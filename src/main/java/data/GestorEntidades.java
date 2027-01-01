package data;

import model.Registrable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GestorEntidades {
    private final List<Registrable> entidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        entidades.add(Objects.requireNonNull(entidad, "La entidad es obligatoria"));
    }

    public List<String> resumirEntidades() {
        return entidades.stream().map(Registrable::mostrarResumen).toList();
    }

    public void mostrarEntidades() {
        resumirEntidades().forEach(System.out::println);
    }
}
