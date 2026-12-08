package tpgrupal;

import java.util.Comparator;
import tpgrupal.Paquete;

public class ComparatorPaquetePeso implements Comparator<Paquete>{

    @Override
    public int compare(Paquete p1, Paquete p2) {
        return p2.getPeso() - p1.getPeso();
    }
}

