package tpgrupal;
import java.util.ArrayList;

public class TreeNode {
    private Integer nivelUrgencia;
    /* private int clue; */
    private TreeNode right;
    private TreeNode left;
    private ArrayList<Paquete> paquetes;

    
    public TreeNode(Paquete p, Integer nivelUrgencia) {
        this.paquetes = new ArrayList<>();
        this.addPaquete(p);
        this.nivelUrgencia = nivelUrgencia;
        this.left = null;
        this.right = null;
    }

    public void addPaquete(Paquete p) {
        this.paquetes.add(p);
    }

    public Integer getNivelUrgencia() {
        return this.nivelUrgencia;
    }

    public boolean isLeaf() {
        if (this.getLeft() == null && this.getRight() == null) {
            return true;
        }
        return false;
    }

    public void setNivelUrgencia(Integer urgencia) {
        this.nivelUrgencia = urgencia;
    }

    public void setLeft(TreeNode n) {
        this.left = n;
    }

    public void setRight(TreeNode n) {
        this.right = n;
    }

    public TreeNode getLeft() {
        return this.left;
    }

    public TreeNode getRight() {
        return this.right;
    }

    public ArrayList<Paquete> getPaquetes() {
        return paquetes;
    }
}
