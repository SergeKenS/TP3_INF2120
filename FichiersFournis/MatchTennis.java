
/**
 * Cette classe modelise les informations sur un match de tennis.
 * Classe fournie pour le TP3 INF2120.
 * @author Melanie Lord
 * @version ETE 2025
 */
public class MatchTennis {
   
   //Tour de ce match : 1st Round, 2nd Round... QuarterFinals, Semifinals, TheFinal
   private String tour;    
   private String gagnant;  //le gagnant de ce match
   private String perdant;  //le perdant de ce match
   private int rangGagnant; //le rang au classement du gagnant de ce match
   private int rangPerdant; //le rang au classement du perdant de ce match
   
   /**
    * Construit un match de tennis en initialisant tous les attributs avec les 
    * valeurs des paramètres correspondants. 
    * 
    * ANTECEDENT : Tous les parametres sont valides.
    * 
    * @param tour le tour de ce match
    * @param gagnant le gagnant de ce match
    * @param perdant le perdant de ce match
    * @param rangGagnant le rang au classement du gagnant de ce match
    * @param rangPerdant le rang au classement du perdant de ce match
    */
   public MatchTennis (String tour, String gagnant, String perdant, int rangGagnant, 
         int rangPerdant) {
      this.tour = tour;
      this.gagnant = gagnant;
      this.perdant = perdant;
      this.rangGagnant = rangGagnant;
      this.rangPerdant = rangPerdant;
   }

   /**
    * Retoune le tour de ce match.
    * @return le tour de ce match
    */
   public String getTour() {
      return tour;
   }

   /**
    * Permet de modifier le tour de ce match par la valeur passee en parametre.
    * @param tour le nouveau tour pour ce match.
    *        ANTECEDENT : le parametre est valide
    */
   public void setTour(String tour) {
      this.tour = tour;
   }

   /**
    * Retoune le gagnant de ce match.
    * @return le gagnant de ce match
    */
   public String getGagnant() {
      return gagnant;
   }

   /**
    * Permet de modifier le gagnant de ce match par la valeur passee en parametre.
    * @param gagnant le nouveau gagnant pour ce match.
    *        ANTECEDENT : le parametre est valide
    */
   public void setGagnant(String gagnant) {
      this.gagnant = gagnant;
   }

   /**
    * Retoune le perdant de ce match.
    * @return le perdant de ce match
    */
   public String getPerdant() {
      return perdant;
   }

   /**
    * Permet de modifier le perdant de ce match par la valeur passee en parametre.
    * @param perdant le nouveau perdant pour ce match.
    *        ANTECEDENT : le parametre est valide
    */
   public void setPerdant(String perdant) {
      this.perdant = perdant;
   }

   /**
    * Retoune le rang du gagnant de ce match.
    * @return le rang gagnant de ce match
    */
   public int getRangGagnant() {
      return rangGagnant;
   }

   /**
    * Permet de modifier le rang du gagnant de ce match par la valeur passee 
    * en parametre.
    * @param rangGagnant le nouveau rang pour le gagnant de ce match.
    *        ANTECEDENT : le parametre est valide
    */
   public void setRangGagnant(int rangGagnant) {
      this.rangGagnant = rangGagnant;
   }

   /**
    * Retoune le rang du perdant de ce match.
    * @return le rang du perdant de ce match
    */
   public int getRangPerdant() {
      return rangPerdant;
   }

   /**
    * Permet de modifier le rang du perdant de ce match par la valeur passee 
    * en parametre.
    * @param rangPerdant le nouveau rang pour le perdant de ce match.
    *        ANTECEDENT : le parametre est valide
    */
   public void setRangPerdant(int rangPerdant) {
      this.rangPerdant = rangPerdant;
   }

}
