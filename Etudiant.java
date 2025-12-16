
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Scanner;
import java.util.Arrays;
public class Etudiant {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int i;
        int n=50;
        Tabetudiant[] et= new Tabetudiant[n];//creation du tableau
        //remplissage du tableau
        for(i=0;i<n;i++){
            System.out.println("Etudiant"+ (i+1));
            System.out.print("Nom:");
            String nom=sc.nextLine();
            System.out.print("Prenom:");
            String prenom=sc.nextLine();
            System.out.print("Adresse:");
            String adresse=sc.nextLine();
            System.out.print("Date de naissance (AAAA-MM-JJ):");
            LocalDate dateN= LocalDate.parse(sc.nextLine());
            System.out.print("Sexe:");
            String sexe=sc.nextLine();
            System.out.print("Telephone:");
            String telephone=sc.nextLine();
            System.out.print("Email:");
            String email=sc.nextLine();
            System.out.println("Note:");
            int note = 0;  
         try  {
             note  = Integer.parseInt(sc.nextLine());
         }catch(Exception e){
             System.out.println(e);
         }
            et[i]= new Tabetudiant(nom,prenom,adresse,dateN,sexe,telephone,email,note);
        }
        //affichage du tableau initial
        System.out.println("Liste des etudiants:");
        for(i=0;i<n;i++){
            System.out.println(
                    "Nom:"+ et[i].nom+
                    " Prenom:"+ et[i].prenom+
                    " Adresse:"+ et[i].adresse+
                    " Age:"+ et[i].getAge()+
                    " Sexe:"+ et[i].sexe+
                    " Telephone:"+ et[i].telephone+
                    " Email:"+ et[i].email+
                    " Note:"+ et[i].note+"\t"
            );
        }
        //tri par age 
        Arrays.sort(et, Comparator.comparingInt(Tabetudiant::getAge));
        //affichage du tableau trié
        System.out.println("Tableau trie par ordre croissant en fonction de l'age:");
        for(i=0; i<n; i++){
            System.out.println(
                "Nom:"+et[i].nom+ 
                " Prenom"+et[i].prenom+
                " Adresse"+et[i].adresse+
                " Age"+et[i].getAge()+
                " Sexe:"+ et[i].sexe+
                " Telephone:"+ et[i].telephone+                
                " Email:"+ et[i].email+
                " Note:"+ et[i].note+"\t");
        }
        //affichage des 5 plus agés
        System.out.println("les 5 etudiants les plus agés:");
        for(i=n-5; i<n; i++){
            System.out.println(
                "Nom:"+et[i].nom+ 
                " Prenom:"+et[i].prenom+
                " Adresse:"+et[i].adresse+
                " Age:"+et[i].getAge()+
                " Sexe:"+ et[i].sexe+
                " Telephone:"+ et[i].telephone+
                " Email:"+ et[i].email+
                " Note:"+ et[i].note+"\t");
        }
        //affichage des 5 moins agés
        System.out.println("les 5 etudiants les moins agés:");
        for(i=0; i<5; i++){
            System.out.println(
                "Nom:"+et[i].nom+ 
                " Prenom:"+et[i].prenom+
                " Adresse:"+et[i].adresse+
                " Age:"+et[i].getAge()+
                " Sexe:"+ et[i].sexe+
                " Telephone:"+ et[i].telephone+
                " Email:"+ et[i].email+
                " Note:"+ et[i].note+"\t");
        }
        //verification de la meilleure et mauvais note
        int maxx=et[0].note;//initialisation de max 
        int minn=et[0].note;//initialisation de min
        
        Tabetudiant best=et[0];
        Tabetudiant nul=et[0];
        
        
        for(i=0;i<n;i++){
            if(et[i].note>maxx){
                maxx=et[i].note;
                best=et[i];
            }
            else if(et[i].note<minn){
                minn=et[i].note;
                nul=et[i];
            }
        }
            //affichage du meilleur et du nul
        System.out.println("l'etudiant qui a la plus mauvaise note est:"+" "+ 
                nul.nom+" "+nul.prenom+" "+nul.adresse+" "+nul.dateN);
        System.out.println("l'etudiant qui a la plus bonne note est:"+" "+
                best.nom+" "+best.prenom+" "+best.adresse+" "+best.dateN);
        //recherche du moins agé
        int minAge=et[0].getAge();
        int ipl=0;//indice du plus jeune
        for(i=0;i<n;i++){
            if(et[i].getAge()<minAge){
                minAge=et[i].getAge();
                ipl=i;
            }
        }
        //suppression par décalage
        for( i=ipl;i<n-1;i++){
            et[i]=et[i+1];//décalage
        }
        n--;//un étudiant a été retiré du tableau
        //affichage aprés suppression
        System.out.println("Tableau aprés suppression:");
        for( i=0; i<n; i++){
            System.out.println("Nom:"+et[i].nom+ 
                " Prenom:"+et[i].prenom+
                " Adresse:"+et[i].adresse+
                " Age:"+et[i].getAge()+
                " Sexe:"+ et[i].sexe+
                " Telephone:"+ et[i].telephone+
                " Email:"+ et[i].email+
                " Note:"+ et[i].note+"\t");
        }
        
    }
}
