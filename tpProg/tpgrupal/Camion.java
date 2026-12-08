package tpgrupal;

import java.util.ArrayList;

public class Camion {

    private String id;
    private String patente;
    private boolean refrigerado;
    private ArrayList<Paquete> paquetes;
    private int capacidadDisponible;

    public Camion(String id, String patente, boolean refrigerado, int capacidad) {
        this.id = id;
        this.patente = patente;
        this.refrigerado = refrigerado;
        this.capacidadDisponible = capacidad;
        this.paquetes = new ArrayList<Paquete>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public boolean isRefrigerado() {
        return refrigerado;
    }

    public void setRefrigerado(boolean refrigerado) {
        this.refrigerado = refrigerado;
    }

    public void asignar(Paquete p) {
        capacidadDisponible -= p.getPeso();
        paquetes.add(p);
    }
    
    public int getCapacidadDisponible() {
        return capacidadDisponible;
    }

    public boolean puedeTransportar(Paquete p) {
        if (p.isTieneAlimentos() && !this.isRefrigerado()) {
            return false;
        }
        return p.getPeso() <= this.getCapacidadDisponible();
    }

    public void desasignar(Paquete p) {
        if (paquetes.remove(p)) {
            capacidadDisponible += p.getPeso();
        }
    }

    public ArrayList<Paquete> getPaquetes() {
        return paquetes;
    }

    @Override
    public String toString() {
        return "Camion [id=" + id +
                ", patente=" + patente +
                ", refrigerado=" + refrigerado +
                ", capacidadDisponible=" + capacidadDisponible + "]";
    }
}
