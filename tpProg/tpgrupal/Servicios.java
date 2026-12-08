package tpgrupal;

import java.util.ArrayList;
import java.util.HashMap;
import tpgrupal.utils.CSVReader;
import java.util.List;

public class Servicios {
    private HashMap<String, Paquete> paquetes;

    private HashMap<String, Camion> camiones;
    private ArrayList<Paquete> [] paquetesClasificados = new ArrayList[2];
    private ArbolBusqueda paquetesABB; 

    // CONSTRUCTOR COMPLEJIDAD:
    // Promedio: O(m + n log n)
    // Peor caso: O(m + n²)
    //
    // m = cantidad de camiones
    // n = cantidad de paquetes
    public Servicios(String pathcamiones, String pathPaquetes) {
        this.paquetes = new HashMap<>();
        this.camiones = new HashMap<>();
        paquetesClasificados[0] = new ArrayList<>();
        paquetesClasificados[1] = new ArrayList<>();
        paquetesABB = new ArbolBusqueda();
        recibirCamiones(pathcamiones);
        recibirPaquetes(pathPaquetes);
    }

    private void recibirPaquetes(String path) {
        CSVReader reader = new CSVReader();

        for (Paquete p : reader.readPaquetes(path)) {
            //cargo el hashmap
            paquetes.put(p.getCodigo(), p);

            //cargo array para servicio 2
            if (p.isTieneAlimentos()){
                paquetesClasificados[1].add(p);
            }
            else{
                paquetesClasificados[0].add(p);
            }

            // cargar ABB de paquetes para el servicio 3
            paquetesABB.add(p);

        }

    }

    private void recibirCamiones(String path) {

        CSVReader reader = new CSVReader();

        for (Camion c : reader.readCamiones(path)) {
            camiones.put(c.getId(), c);
        }
    }
    //SERVICIO1: Complejidad: O(1)
    public Paquete servicio1(String codigo) {
        if (!paquetes.containsKey(codigo)) {
            return null;
        }
        return paquetes.get(codigo);
    }

    //SERVICIO2 "Mejorada la complejidad ": Complejidad: O(1) al guardar en dos arrays distintos en base a si tienen alimentos o no,
    //podemos devolverlos directamente
    public List<Paquete> servicio2(boolean contieneAlimentos) {
        if(contieneAlimentos){
            return new ArrayList<Paquete>(paquetesClasificados[1]);
        }
        return  new ArrayList<Paquete>(paquetesClasificados[0]);
    }

        // SERVICIO 3:
        // Promedio: O(log n + k)
        // Peor caso: O(n + k)
        //
        // n = cantidad de nodos del ABB (niveles de urgencia distintos)
        // k = cantidad de paquetes devueltos
    public ArrayList<Paquete> servicio3(int urgenciaMinima, int urgenciaMaxima) {
        return paquetesABB.getBetweenUrgencias(urgenciaMinima,urgenciaMaxima);
    }

    public HashMap<String, Paquete> getPaquetes() {
        return paquetes;
    }

    public HashMap<String, Camion> getCamiones() {
        return camiones;
    } 
}