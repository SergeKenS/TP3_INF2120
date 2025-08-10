

import java.time.LocalDate;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

/**
 * Cette classe modelise un tournoi de tennis.
 * Classe fournie pour le TP3 INF2120
 * @author Melanie Lord
 * @version ETE 2025
 */
public class TournoiTennis {
   //Separateur de champs 
   private static final String SEP = "|";  
   
   private String lieu;   //Le lieu du tournoi
   private String nom;    //Le nom du tournoi
   
   //Grand Slam, ATP250, ATP500, Masters 1000, ou Masters Cup
   private String type;   
   
   private boolean exterieur = true;  //false si interieur
   private String surface;            //Hard, Clay, Grass
   
   //la date de la finale de ce tournoi (dernier match)
   private LocalDate dateFinale;      
   
   //La liste de tous les matchs de ce tournoi (dans l'ordre, du premier match
   //au dernier match (qui est la finale)
   private List<MatchTennis> matchs = new ArrayList<>();
   
   /**
    * Construit un tournoi de tennis en initialisant les attributs avec les 
    * valeurs des paramètres correspondants. La liste des matchs est instanciee
    * mais demeure vide. Utilisez setMatchs(...) pour modifier la liste 
    * des matchs.
    * 
    * ANTECEDENT : Tous les parametres sont valides.
    * 
    * @param lieu le lieu de ce tournoi (ville)
    * @param nom le nom de ce tournoi
    * @param type le type de ce tournoi (series) : 
    *             ATP250, ATP500, Grand Slam, Masters 1000 ou Masters Cup
    * @param exterieur vrai si terrain exterieur, faux sinon
    * @param surface le type de surface du terrain : Hard, Clay ou Grass
    * @param dateFinale la date de la finale de ce tournoi
    */
   public TournoiTennis(String lieu, String nom, String type, boolean exterieur, 
         String surface, LocalDate dateFinale) {
      this.lieu = lieu;
      this.nom = nom;
      this.type = type;
      this.exterieur = exterieur;
      this.surface = surface;
      this.dateFinale = dateFinale;
   }

   /**
    * Retoune le lieu de ce tournoi.
    * @return le lieu de ce tournoi
    */
   public String getLieu() {
      return lieu;
   }

   /**
    * Permet de modifier le lieu de ce tournoi par la valeur passee en parametre.
    * @param lieu le nouveau lieu pour ce tournoi.
    *        ANTECEDENT : le parametre est valide
    */
   public void setLieu(String lieu) {
      this.lieu = lieu;
   }

   /**
    * Retourne le nom de ce tounoi.
    * @return le nom de ce tounoi
    */
   public String getNom() {
      return nom;
   }

   /**
    * Permet de modifier le nom de ce tournoi par la valeur passee en parametre.
    * @param nom le nouveau nom pour ce tournoi
    *        ANTECEDENT : le parametre est valide
    */
   public void setNom(String nom) {
      this.nom = nom;
   }

   /**
    * Retourne le type de ce tounoi.
    * @return le type de ce tounoi
    */
   public String getType() {
      return type;
   }

   /**
    * Permet de modifier le type (series) de ce tournoi par la valeur passee
    * en parametre.
    * @param type le nouveau type (series) pour ce tournoi
    *        ANTECEDENT : le parametre est valide
    */
   public void setType(String type) {
      this.type = type;
   }

   /**
    * Retourne vrai si terrain exterieur, faux si interieur.
    * @return vrai si terrain extérieur, faux si interieur
    */
   public boolean isExterieur() {
      return exterieur;
   }

   /**
    * Permet de modifier si ce tournoi est exterieur ou interieur.
    * @param exterieur vrai pour un tournoi exterieur, faux si interieur
    */
   public void setExterieur(boolean exterieur) {
      this.exterieur = exterieur;
   }

   /**
    * Retourne le type de surface des terrains de ce tounoi.
    * @return le type de surface des terrains de ce tounoi
    */
   public String getSurface() {
      return surface;
   }

   /**
    * Permet de modifier le type de surface des terrains de ce tournoi 
    * par la valeur passee en parametre.
    * @param surface la nouvelle surface des terrains pour ce tournoi
    *        ANTECEDENT : le parametre est valide
    */
   public void setSurface(String surface) {
      this.surface = surface;
   }

   /**
    * Retourne la date de la finale de ce tounoi.
    * @return la date de la finale de ce tounoi
    */
   public LocalDate getDateFinale() {
      return dateFinale;
   }

   /**
    * Permet de modifier la date de la finale de ce tournoi par la valeur passee
    * en parametre.
    * @param dateFinale la nouvelle date de la finale pour ce tournoi
    *        ANTECEDENT : le parametre est valide
    */
   public void setDateFinale(LocalDate dateFinale) {
      this.dateFinale = dateFinale;
   }

   /**
    * Retourne la liste des matchs de ce tounoi.
    * @return la liste des matchs de ce tounoi
    */
   public List<MatchTennis> getMatchs() {
      return matchs;
   }

   /**
    * Permet de modifier la liste des matchs de ce tournoi.
    * @param matchs la nouvelle liste des matchs pour ce tournoi
    *        ANTECEDENT : le parametre est valide
    */
   public void setMatchs(List<MatchTennis> matchs) {
      this.matchs = matchs;
   }
   
   /**
    * Retourne le nombre de matchs de ce tournoi.
    * @return le nombre de matchs de ce tournoi
    */
   public int getNbrMatchs() {
      return matchs.size();
   }

   /**
    * Construit une representation sous forme de chaine de caracteres de 
    * ce tournoi.
    * @return une representation sous forme de chaine de caracteres de 
    * ce tournoi
    */
   public String toString() {
      return lieu + SEP + nom + SEP + type + SEP + getMatchs().size() + " matchs"
         + SEP + (exterieur ? "Exterieur" : "Interieur") + SEP + surface + SEP 
         + getNomEtRangGagnant() + SEP + getNomEtRangPerdant() + SEP + dateFinale; 
      
   }
   
   /**
    * Construit une chaine de caracteres contenant le nom et le rang du gagnant
    * de la finale de ce tournoi, sous le format suivant : 
    * 
    *   "NomJoueur(rang)" où NomJoueur est son nom suivi d'un espace suivi de la 
    *                     premiere lettre de son prenom, suivi d'un point.
    * 
    * @return une chaine de caracteres contenant le nom et le rang du gagnant
    *         de la finale de ce tournoi
    */
   public String getNomEtRangGagnant() {
      return getMatchFinal().getGagnant()
         + "(" + getMatchFinal().getRangGagnant() + ")";
   }
   
   /**
    * Construit une chaine de caracteres contenant le nom et le rang du perdant
    * de la finale de ce tournoi, sous le format suivant : 
    * 
    *   "NomJoueur(rang)" où NomJoueur est son nom suivi d'un espace suivi de la 
    *                     premiere lettre de son prenom, suivi d'un point.
    * 
    * @return une chaine de caracteres contenant le nom et le rang du perdant
    *         de la finale de ce tournoi
    */
   public String getNomEtRangPerdant() {
      return getMatchFinal().getPerdant()
         + "(" + getMatchFinal().getRangPerdant() + ")";
   }
   
   /**
    * Retourne le dernier match (le match de la finale) de ce tournoi.
    * @return le dernier match (le match de la finale) de ce tournoi
    */
   public MatchTennis getMatchFinal() {
      return matchs.get(matchs.size() - 1);
   }

   /**
    * Construit et retourne un hashcode pour ce tournoi.  
    * Si deux tournois t1 et t2 sont egaux (t1.equals(t2) retourne true), cette 
    * methode retourne le meme hashcode pour t1 et t2.
    * 
    * Note : 
    *    Cette methode est necessaire pour que l'utilisation de la methode 
    *    Stream.distinct() sur un stream de tournois fonctionne.
    * 
    * @return un hashcode pour ce tournoi. 
    */
   @Override
   public int hashCode() {
      int hash = 17;
      hash = 31 * hash + Objects.hashCode(this.lieu);
      hash = 31 * hash + Objects.hashCode(this.nom);
      hash = 31 * hash + Objects.hashCode(this.dateFinale); 
         
      return hash;
   }

   /**
    * Deux tournois sont consideres egaux si leurs attributs lieu, nom, 
    * et dateFinale sont egaux.
    * 
    * Si obj est null, cette methode retourne false.
    * 
    * @param obj le tournoi avec lequel on veut comparer ce tournoi.
    * @return true si ce tournoi est egal a obj, false sinon.
    */
   @Override
   public boolean equals(Object obj) {
      TournoiTennis autreTournoi;
      boolean egaux = this == obj;
      
      if (!egaux) {
         if (obj != null && getClass() == obj.getClass()) {
            autreTournoi = (TournoiTennis)obj;
         
            egaux = Objects.equals(this.lieu, autreTournoi.lieu)
                  && Objects.equals(this.nom, autreTournoi.nom)
                  && Objects.equals(this.dateFinale, autreTournoi.dateFinale); 
         }
      }
      
      return egaux;
   }

}
