package tpgrupal;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        String pathCamiones = "tpgrupal/datasets/Camiones.csv";
        String pathPaquetes = "tpgrupal/datasets/Paquetes.csv";

        Servicios servicios = new Servicios(pathCamiones, pathPaquetes);
        String paqueteId= "P002";
        System.out.println("Prueba del servicio 1, traemos el paquete con el codigo buscado: "+ paqueteId);
        Paquete paquete = servicios.servicio1(paqueteId);
        System.out.println(paquete);
        System.out.println();

        System.out.println("Prueba del servicio 2, traemos los paquetes que contienen o no alimentos, en este caso NO: ");
        List<Paquete> paquetesSinAlimentos = servicios.servicio2(false);
        System.out.println(paquetesSinAlimentos);
        System.out.println();

        int urgeMin = 5, urgeMax= 85;
        System.out.println("Prueba del servicio 3, traemos los paquetes que su Urgencia esta dentro de los rangos establecidos (inclusive): "+ urgeMin + " - "+ urgeMax+ ".");
        ArrayList<Paquete> paquetesEntreMinYMax = servicios.servicio3(urgeMin, urgeMax);
        System.out.println(paquetesEntreMinYMax);
        System.out.println();

        ArrayList<Paquete> paquetes =
            new ArrayList<>(servicios.getPaquetes().values());

        ArrayList<Camion> camiones =
            new ArrayList<>(servicios.getCamiones().values());

        System.out.println("Los paquetes cargados: ");
        System.out.println(paquetes);
        System.out.println();

        System.out.println("Los camiones cargados: ");
        System.out.println(camiones);
        System.out.println();

        // BACKTRACKING
        BackTracking bt = new BackTracking();
        Solucion solBT = bt.backtracking(paquetes, camiones);

        System.out.println("BACKTRACKING");
        System.out.println("Solución obtenida:");

        for (String idCamion : solBT.getAsignaciones().keySet()) {
            System.out.print("Camión " + idCamion + ": ");

            for (Paquete p : solBT.getAsignaciones().get(idCamion)) {
                System.out.print(p.getCodigo() + " ");
            }

            System.out.println();
        }

        System.out.println("Peso no asignado: "
                + solBT.getPesoNoAsignado() + " kg");

        System.out.println("Métrica (estados generados): "
                + bt.getMetrica());

        System.out.println("\n----------------------\n");

        // GREEDY
        Greedy greedy = new Greedy();
        Solucion solG = greedy.greedy(paquetes, camiones);

        System.out.println("GREEDY");
        System.out.println("Solución obtenida:");

        for (String idCamion : solG.getAsignaciones().keySet()) {
            System.out.print("Camión " + idCamion + ": ");

            for (Paquete p : solG.getAsignaciones().get(idCamion)) {
                System.out.print(p.getCodigo() + " ");
            }

            System.out.println();
        }

        System.out.println("Peso no asignado: "
                + solG.getPesoNoAsignado() + " kg");

        System.out.println("Métrica (candidatos considerados): "
                + greedy.getMetrica());
    
    

    }
}