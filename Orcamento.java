public class Orcamento {
    
    private Double gasto;
    private Double maoDeObra;
    private Peca peca;
    private Material material;

/*-------------------------Encapsulamento-gasto----------------------------------------------------------- */

    public Double getGasto() {
        return this.gasto;
    }

    public void setGasto( Double gasto ) {
        this.gasto = gasto;
    }
    
/*-------------------------Encapsulamento-maoobra----------------------------------------------------------- */

    public Double getMaoObra() {
        return this.maoDeObra;
    }

    public void setMaoObra( Double maoDeObra ) {
        this.maoDeObra = maoDeObra;
    }

    public Peca getPeca() {
       return this.peca;
    }

    public Material getMaterial() {
        return this.material;
     }
 

}
