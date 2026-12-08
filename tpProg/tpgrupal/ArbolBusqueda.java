package tpgrupal;
import java.util.ArrayList;


public class ArbolBusqueda {
	private TreeNode root;

	public ArbolBusqueda() {
    this.root = null;
	}

	public TreeNode getRoot() {
		return this.root;
	}

	public void setRoot(TreeNode r) {
		this.root = r;
	}

	public boolean isEmpty() {
		return this.root == null;
	}

	public void add(Paquete p) {
    	if (root == null) {
        	root = new TreeNode(p, p.getNivelUrgencia());
    	} else {
        	add(root, p, p.getNivelUrgencia());
    	}
	}

	private void add(TreeNode actual, Paquete p, Integer value) {
		if (actual.getNivelUrgencia() > value) {
			if (actual.getLeft() == null) {
				TreeNode temp = new TreeNode(p, value);
				actual.setLeft(temp);
			} else {
				add(actual.getLeft(), p, value);
			}
		}

		if (actual.getNivelUrgencia() == value) {
			actual.addPaquete(p);
		}

		if (actual.getNivelUrgencia() < value) {
			if (actual.getRight() == null) {
				TreeNode temp = new TreeNode(p, value);
				actual.setRight(temp);
			} else {
				add(actual.getRight(), p, value);
			}
		}
	}

	public ArrayList<Paquete> getBetweenUrgencias(int minima, int maxima) {
		ArrayList<Paquete> paquetes = new ArrayList<>();
		this.getBetweenUrgencias(this.root, minima, maxima, paquetes);
		return paquetes; 
	}

	private void getBetweenUrgencias(TreeNode actual, Integer urgenciaMinima,Integer urgenciaMaxima, ArrayList<Paquete> l) {
		if (actual == null) {
			return;
		}

		if (actual.getLeft() != null && actual.getNivelUrgencia() > urgenciaMinima) {
			this.getBetweenUrgencias(actual.getLeft(), urgenciaMinima, urgenciaMaxima, l);
		}
		
		if(actual.getNivelUrgencia()>=urgenciaMinima && actual.getNivelUrgencia()<=urgenciaMaxima){
			l.addAll(actual.getPaquetes());
		}

		if (actual.getRight() != null && actual.getNivelUrgencia()<urgenciaMaxima) {
			this.getBetweenUrgencias(actual.getRight() , urgenciaMinima, urgenciaMaxima, l);
		}

		return ;
	}
}