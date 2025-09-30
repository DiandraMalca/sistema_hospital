package org.jcr.entidades;

import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@ToString(onlyExplicitlyIncluded = true)
public class HistoriaClinica implements Serializable {

    private static int contador = 1;

    @ToString.Include
    private final int numeroHistoria;

    @ToString.Include
    private final String pacienteDni; // evitamos incluir todo el Paciente

    private final List<String> diagnosticos = new ArrayList<>();
    private final List<String> tratamientos = new ArrayList<>();
    private final List<String> alergias = new ArrayList<>();

    public HistoriaClinica(Paciente paciente) {
        this.numeroHistoria = contador++;
        this.pacienteDni = paciente.getDni();
    }

    public void agregarDiagnostico(String diagnostico) {
        diagnosticos.add(diagnostico);
    }

    public void agregarTratamiento(String tratamiento) {
        tratamientos.add(tratamiento);
    }

    public void agregarAlergia(String alergia) {
        alergias.add(alergia);
    }
}
