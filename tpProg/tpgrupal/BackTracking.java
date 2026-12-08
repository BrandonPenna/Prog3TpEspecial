package tpgrupal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class BackTracking {
    private int metrica;
    private Solucion mejorSolucion;
    private int mejorPesoNoAsignado;

    /*
     * ESTRATEGIA:
     * Se procesan los paquetes uno por uno. Para cada
     * paquete se generan todas las alternativas posibles:
     * asignarlo a un camión válido o dejarlo sin asignar.
     *
     * Al llegar al final se calcula el peso total de los
     * paquetes no asignados y se conserva la mejor solución
     * encontrada.
     *
     * Se utiliza una poda para evitar explorar estados cuyo
     * peso no asignado ya es peor que el de la mejor solución.
     */

    public Solucion backtracking(ArrayList<Paquete> paquetes, ArrayList<Camion> camiones) {
        
        HashMap<String, ArrayList<Paquete>> actual = new HashMap<>();

        for (Camion c : camiones) {
            actual.put(c.getId(), new ArrayList<>());
        }

        this.mejorPesoNoAsignado = Integer.MAX_VALUE;
        this.mejorSolucion = new Solucion();
        this.metrica = 0;

        resolver(paquetes, camiones, 0, actual, 0);

        return mejorSolucion;
    }

    private void resolver(ArrayList<Paquete> paquetes,
            ArrayList<Camion> camiones,
            int pos,
            HashMap<String, ArrayList<Paquete>> actual,
            int pesoNoAsignado) {

        metrica++;

        if (pos == paquetes.size()) {

            if (pesoNoAsignado < mejorPesoNoAsignado) {

                mejorPesoNoAsignado = pesoNoAsignado;

                mejorSolucion.setPesoNoAsignado(pesoNoAsignado);
                mejorSolucion.copiarAsignaciones(actual);
            }

            return;
        }

        Paquete paqueteActual = paquetes.get(pos);

        // probar asignarlo a cada camión
        for (Camion camion : camiones) {

            if (camion.puedeTransportar(paqueteActual)) {
                
                camion.asignar(paqueteActual);
                actual.get(camion.getId()).add(paqueteActual);

                resolver(paquetes,
                        camiones,
                        pos + 1,
                        actual,
                        pesoNoAsignado);

                actual.get(camion.getId()).remove(paqueteActual);
                camion.desasignar(paqueteActual);
            }
        }

        int nuevoPesoNoAsignado = pesoNoAsignado + paqueteActual.getPeso();

        // podar antes de llamar a recursiva para evitar llamados innecesarios
        if (nuevoPesoNoAsignado >= mejorPesoNoAsignado) {
            return;
        }

        // dejarlo sin asignar
        resolver(paquetes,
                camiones,
                pos + 1,
                actual,
                nuevoPesoNoAsignado);
    }

    public int getMetrica() {
        return metrica;
    }

}
