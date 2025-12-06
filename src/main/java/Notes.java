public class Notes {
    private  Etudiants etudiants;
    private  Matiere matiere;
    private double valeur;

    //CONSTRUTEUR
    public Notes(Etudiants etudiants, Matiere matiere, double valeur){
        this.etudiants = etudiants;
        this.matiere = matiere;
        this.valeur = valeur;
    }

    //Getters
    public Etudiants getEtudiants(){
        return etudiants;
    }

    public Matiere getMatiere(){
        return matiere;
    }

    public double getValeur(){
        return valeur;
    }


}



