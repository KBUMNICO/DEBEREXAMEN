package ec.edu.taller;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GestorIncidentes {

    private Queue<IncidenteSeguridad> colaIncidentes;
    private int capacidadMaxima;

    public GestorIncidentes(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.colaIncidentes = new LinkedList<>();
    }

    public boolean registrarIncidente(IncidenteSeguridad incidente) {

        if (incidente == null) {
            return false;
        }

        if (incidente.getCodigo() == null || incidente.getCodigo().trim().isEmpty()) {
            return false;
        }

        if (colaIncidentes.size() >= capacidadMaxima) {
            return false;
        }

        String codigoLimpio = incidente.getCodigo().trim();

        if (existeIncidente(codigoLimpio)) {
            return false;
        }

        incidente.setCodigo(codigoLimpio);
        incidente.setEstado("PENDIENTE");

        colaIncidentes.offer(incidente);
        return true;
    }

    public boolean existeIncidente(String codigo) {

        if (codigo == null || codigo.trim().isEmpty()) {
            return false;
        }

        String codigoBuscado = codigo.trim();

        for (IncidenteSeguridad inc : colaIncidentes) {
            if (inc.getCodigo() != null && inc.getCodigo().trim().equals(codigoBuscado)) {
                return true;
            }
        }

        return false;
    }

    public IncidenteSeguridad consultarSiguienteIncidente() {
        return colaIncidentes.peek();
    }

    public IncidenteSeguridad atenderSiguienteIncidente() {

        IncidenteSeguridad incidente = colaIncidentes.poll();

        if (incidente != null) {
            incidente.setEstado("ATENDIDO");
        }

        return incidente;
    }

    public int contarIncidentesPendientes() {
        return colaIncidentes.size();
    }

    public int consultarEspaciosDisponibles() {
        return capacidadMaxima - colaIncidentes.size();
    }

    public List<IncidenteSeguridad> listarIncidentes() {
        return new ArrayList<>(colaIncidentes);
    }
}