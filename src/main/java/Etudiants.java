import java.util.ArrayList;
import java.util.List;

public class Etudiants {
    private String matricule;
    private String nom;
    private String prenom;
    private int age;
    private List<Notes> notes;

    //CONSTRUCTEUR
    public Etudiants(String matricule, String nom, String prenom, int age){
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.notes = new ArrayList<>();
    }
    // Method pour ajouter une note
    public void ajouterNote(Notes notes){
        this.notes.add(notes);
    }

    // Method cle pour calculer la moyenne
    public double calculerMoyenne(){
        double sommeNotesPonderes = 0;
        int sommeCoef = 0;

        for (Notes note : notes){
            double valeurNotes = note.getValeur();
            int coef = note.getMatiere().getCoef();

            sommeNotesPonderes += valeurNotes * coef;
            sommeCoef+=coef;
        }
        if (sommeCoef == 0){
            return 0.0;
        }

        return sommeNotesPonderes / sommeCoef;

    }
}

