package tpgrupal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class Greedy {

    private int metrica;

    /*
     * Estrategia:
     * Los paquetes se ordenan de mayor a menor peso.
     * Para cada paquete se selecciona el camión válido
     * con menor capacidad disponible que pueda transportarlo.
     * De esta forma se intenta aprovechar mejor el espacio
     * de los camiones y reducir el peso total no asignado.
     */
    public Solucion greedy(ArrayList<Paquete> paquetes,
        ArrayList<Camion> camiones) {
        metrica = 0;
        Solucion solucion = new Solucion();

        HashMap<String, ArrayList<Paquete>> asignaciones = new HashMap<>();
        for (Camion camion : camiones) {
            asignaciones.put(camion.getId(), new ArrayList<Paquete>());
        }
        
        Comparator<Paquete> comp = new ComparatorPaquetePeso();
        Collections.sort(paquetes,comp);

        int pesoNoAsignado = 0;

        for (Paquete paquete : paquetes) {

            Camion mejorCamion = seleccionarCamion(camiones, paquete);

            if (mejorCamion != null) {

                mejorCamion.asignar(paquete);

                asignaciones.get(mejorCamion.getId())
                            .add(paquete);

            } else {
                pesoNoAsignado += paquete.getPeso();
            }
        }

        solucion.setPesoNoAsignado(pesoNoAsignado);
        solucion.setAsignaciones(asignaciones);

        return solucion;
    }
    
    public Camion seleccionarCamion(ArrayList<Camion> camiones, Paquete paquete){
        Camion mejorCamion = null;
        
        for (Camion camion : camiones) {
            metrica++;
            if (camion.puedeTransportar(paquete)) {
                if (mejorCamion == null || camion.getCapacidadDisponible() < mejorCamion.getCapacidadDisponible()) {
                    mejorCamion = camion;
                }
            }
        }
        return mejorCamion;
    }



    public int getMetrica() {
        return metrica;
    }
}
