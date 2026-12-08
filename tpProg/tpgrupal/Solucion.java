package tpgrupal;

import java.util.ArrayList;
import java.util.HashMap;

public class Solucion {

    private int pesoNoAsignado;
    private HashMap<String, ArrayList<Paquete>> asignaciones;

    public Solucion() {
        this.pesoNoAsignado = Integer.MAX_VALUE;
        this.asignaciones = new HashMap<>();
    }

    public int getPesoNoAsignado() {
        return pesoNoAsignado;
    }

    public void setPesoNoAsignado(int pesoNoAsignado) {
        this.pesoNoAsignado = pesoNoAsignado;
    }

    public HashMap<String, ArrayList<Paquete>> getAsignaciones() {
        return asignaciones;
    }

    public void setAsignaciones(HashMap<String, ArrayList<Paquete>> asignaciones) {
        this.asignaciones = asignaciones;
    }

    /**
     * Copia profunda de una solución actual.
     */
    public void copiarAsignaciones(HashMap<String, ArrayList<Paquete>> actual) {

        asignaciones = new HashMap<>();

        for (String idCamion : actual.keySet()) {
            ArrayList<Paquete> copiaLista = new ArrayList<>();

            for (Paquete p : actual.get(idCamion)) {
                copiaLista.add(p);
            }

            asignaciones.put(idCamion, copiaLista);
        }
    }
}