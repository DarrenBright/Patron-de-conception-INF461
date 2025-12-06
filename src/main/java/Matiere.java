public class Matiere {
    private String code;
    private String nom;
    private int coef;

    //Constructeur
    public Matiere(String code, String nom , int coef){
        this.code = code;
        this.nom = nom;
        this.coef = coef;
    }

    //Getter
    public String getCode(){
        return code;
    }

    public String getNom(){
        return nom;
    }

    public int getCoef() {
        return coef;
    }
}


