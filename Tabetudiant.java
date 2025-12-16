

import java.time.LocalDate;
import java.time.Period;

public class Tabetudiant {
    String nom;
    String prenom;
    String adresse;
    LocalDate dateN;
    int age;
    String sexe;
    String telephone;
    String email;
    int note;
//constructeur Tabetudiant avec arguments
    public Tabetudiant(String nom, String prenom, String adresse,LocalDate dateN,String sexe,
            String telephone,String email,int note) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.dateN= dateN;
        this.sexe = sexe;
        this.telephone = telephone;
        this.email = email;
        this.note = note;
    }
    //methode pour calculer l'age
    public int getAge(){
        return Period.between(dateN, LocalDate.now()).getYears();
}

    
}

