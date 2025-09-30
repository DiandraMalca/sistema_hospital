package org.jcr.entidades;

import lombok.Getter;
import lombok.NonNull;
import lombok.ToString;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
@ToString(onlyExplicitlyIncluded = true)
public class Sala implements Serializable {

    @NonNull
    @ToString.Include
    private final String numero;

    @NonNull
    @ToString.Include
    private final String tipo;

    private final Departamento departamento; // NO incluir en ToString para evitar recursión

    private final List<Cita> citas = new ArrayList<>();

    public Sala(String numero, String tipo, Departamento departamento) {
        this.numero = numero;
        this.tipo = tipo;
        this.departamento = departamento;
    }

    public void addCita(Cita cita) {
        this.citas.add(cita);
    }

    public List<Cita> getCitas() {
        return Collections.unmodifiableList(citas);
    }
}
