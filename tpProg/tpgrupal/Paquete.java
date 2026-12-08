package tpgrupal;

public class Paquete {
	private String id;
	private String codigo;
	private int peso;
	private boolean tieneAlimentos;
	private int nivelUrgencia;

	public Paquete(String id, String codigo, int peso, boolean tieneAlimentos, int nivelUrgencia) {
		this.id = id;
		this.codigo = codigo;
		this.peso = peso;
		this.tieneAlimentos = tieneAlimentos;
		this.nivelUrgencia = nivelUrgencia;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public int getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}

	public boolean isTieneAlimentos() {
		return tieneAlimentos;
	}

	public void setTieneAlimentos(boolean tieneAlimentos) {
		this.tieneAlimentos = tieneAlimentos;
	}

	public int getNivelUrgencia() {
		return nivelUrgencia;
	}

	public void setNivelUrgencia(int nivelUrgencia) {
		this.nivelUrgencia = nivelUrgencia;
	}

	@Override
	public String toString() {
		return "Paquete [codigo=" + codigo +
				", peso=" + peso +
				", alimentos=" + tieneAlimentos +
				", urgencia=" + nivelUrgencia + "]";
	}

}