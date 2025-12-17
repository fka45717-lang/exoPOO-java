
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Scanner;
import java.util.Arrays;
public class Etudiant {
    public static void afficherEt(Tabetudiant et){
        System.out.println(
                        "Nom:"+ et.nom+
                        " Prenom:"+ et.prenom+
                        " Adresse:"+ et.adresse+
                        " Age:"+ et.getAge()+
                        " Sexe:"+ et.sexe+
                        " Telephone:"+ et.telephone+
                        " Email:"+ et.email+
                        " Note:"+ et.note+"\t"
                        );
    }
    public static void afficherT(Tabetudiant[]et,int n){
        if (n==0){
            System.out.println("Aucun etudiant");
        }
        for(int i=0; i<n; i++){
            afficherEt(et[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int i;
        int n=50;
        Tabetudiant[] et= new Tabetudiant[n];//creation du tableau
        int choix=0;
         
        do{
            System.out.println("\n===MENU===");
            System.out.println("1. Saisir les etudiants");
            System.out.println("2. Afficher les etudiants");
            System.out.println("3. Trier par age et affichage");
            System.out.println("4. Afficher les 5 etudiants les plus ages");
            System.out.println("5. Afficher les 5 etudiants les moins ages");
            System.out.println("6. Bonne et mauvaise note");
            System.out.println("7. Supprimer le moins agé");
            System.out.println("0. Quitter");
            System.out.print("Votre choix:");
            choix = Integer.parseInt(sc.nextLine());
            
            switch(choix){
                case 1:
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
                break;
                case 2:
                    //affichage du tableau initial
                    afficherT(et,n);
                    break;
                case 3:
                    //tri par age 
                    Arrays.sort(et, Comparator.comparingInt(Tabetudiant::getAge));
                    //affichage du tableau trié
                    System.out.println("Tableau trie par ordre croissant en fonction de l'age:");
                    afficherT(et,n);
                    break;
                case 4:
                    //affichage des 5 plus agés
                    System.out.println("les 5 etudiants les plus agés:");
                    for(i=n-5; i<n; i++){
                        afficherEt(et[i]);
                    }
                    break;
                case 5:
                    //affichage des 5 moins agés
                    System.out.println("les 5 etudiants les moins agés:");
                    for(i=0; i<5; i++){
                    afficherEt(et[i]);
                    }
                    break;
                case 6:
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
                    System.out.println("l'etudiant qui a la plus mauvaise note est:");
                    afficherEt(nul);
                    System.out.println("l'etudiant qui a la plus bonne note est:");
                    afficherEt(best);
                    break;
                case 7:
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
                    afficherT(et,n);
                
                    break;
                case 0:
                    System.out.println("Fin du programme");
                    break;
                default:
                    System.out.println("Choix invalide");
                    
            }
        }while(choix!=0);        
    }
}
