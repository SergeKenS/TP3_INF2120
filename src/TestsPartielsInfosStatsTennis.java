

import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;


/**
 * Classe de tests PARTIELS pour la classe InfosStatsTournois.
 * Classe fournie dans le cadre du TP3 de INF2120.
 * 
 * Ces tests ne couvrent pas toutes les methodes de la classe 
 * InfosStatsTournois et ne couvrent pas tous les cas des methodes 
 * testees. Vous devez donc faire vos propres tests pour une couverture 
 * complete.
 * 
 * ----------------------------
 * AVANT D'EXÉCUTER LES TESTS :
 * ----------------------------
 * 
 * 1) Enlevez le private de l'attribut tournois dans la classe InfosStatsTournois. 
 *    N'OUBLIEZ PAS de le remettre avant de rendre votre classe.
 * 
 * 2) Placez le fichier tournoisToString.txt a la racine de votre projet.
 * 
 * 3) Placez le fichier atp_matches_2019.csv a la racine de votre projet.
 * 
 * 4) Placez cette classe dans le paquetage par defaut de votre projet et 
 *    executez la methode main.
 * 
 * @author melanie lord
 * @version Ete 2025
 */
public class TestsPartielsInfosStatsTennis {
   
   /**
    * Affiche un message de fin des tests et rappel de remettre le mot 
    * "private" devant l'attribut d'instance.
    */
   private static void finTests() {
      System.out.println("\nFIN DES TESTS\n\n");
      JOptionPane.showMessageDialog(null, 
         "N'OUBLIEZ PAS de remettre le \"private\""
            + "devant votre attribut d'instance !", "*** IMPORTANT ***", 
         JOptionPane.WARNING_MESSAGE);
   }

   /**
    * Lit le fichier fic et retourne son contenu.
    * @param fic le fichier a lire.
    * @return le contenu du fichier fic.
    */
   private static String lireFic(String fic) {
      Path chemin;
      String s = "";
      Scanner lecteur;
      try {
         chemin = Paths.get(fic);
         lecteur = new Scanner(chemin).useDelimiter("\n");;
         while (lecteur.hasNext()) {
            s = s + "\n" + lecteur.next();
         }
      } catch (IOException e) {
         //ne devrait pas se produire
         e.printStackTrace();
      }
      return s;
   }
   
   /**
    * Retourne une representation sous forme de chaine de caracteres du match
    * de tennis m.
    * @param m le match de tennis dont on veut une representation sous forme de
    *          chaine de caracteres.
    * @return une representation sous forme de chaine de caracteres du match
    *         de tennis m
    */
   private static String matchToString(MatchTennis m) {
      String s = "";
      if (m == null) {
         s = "Match null";
      } else {
         s = m.getTour() + " | G:" + m.getGagnant() + "(" + m.getRangGagnant() 
            + ")" + " | P:" + m.getPerdant() + "(" + m.getRangPerdant() +  ")";
      }
      return s;
   }
   
   /**
    * Retourne une representation sous forme de chaine de caracteres de stats.
    * @param stats l'objet dont on veut une representation sous forme de
    *          chaine de caracteres.
    * @return une representation sous forme de chaine de caracteres de stats.
    */
   private static String infosStatsTennisToString(InfosStatsTennis stats) {
      List<TournoiTennis> tournois;
      List<MatchTennis> matchs;
      String s = "";
      
      if (stats == null) {
         s = "INFOS STATS TENNIS null\n";
      } else {
         tournois = stats.tournois;
         if (tournois == null) {
            s = "TOURNOIS null\n";
         } else {
            for (TournoiTennis t : tournois) {
               if (t != null) {
                  s = s + t + "\n";
                  matchs = t.getMatchs();
                  if (matchs != null) {
                     for (MatchTennis m : matchs) {
                        s = s + "   " + matchToString(m) + "\n";
                     }
                  } else {
                     s = s + "   Liste matchs null";
                  }
               } else {
                  s = s + "Tournoi null" + "\n";
               }
            }
         }
      }
      
      return s;
   }
   
   /**
    * Retourne une chaine representant le tableau donne.
    * @param <T> le type des elements dans le tableau tab
    * @param tab le tableau a transformer en String
    * @return une chaine representant le tableau tab.
    */
   private static <T> String tabToString(T[] tab) {
      String s = "[\n";
      if (tab == null) {
         s = "null";
      } else if (tab.length == 0) {
         s = "[]";
      } else {
         for (T elt : tab) {
            s = s + "  " + elt + "\n";
         }
         s = s + "]";
      }
      return s;
   }
   
   //------------------------------
   // TESTS PARTIELS
   //------------------------------
   
   /**
    * Tests divers pour la classe InfosStatsTennis.
    */
   public static void testsDivers() {      
      InfosStatsTennis ist = null;
      String attendu, attendu2, trouve;
      String[] tAttendu, tTrouve;
      TournoiTennis[] tabTournoisAtt, tabTournoisTrouv;
      
      try {

         try {
            System.out.println("DEBUT DES TESTS\n");
            
            System.out.println("1. ist = new InfosStatsTennis"
               + "(\"atp_matches_2019.csv\")\n");
            ist = new InfosStatsTennis("atp_matches_2019.csv");
            
            //Le fichier tournoisToString.txt contient la liste des 
            //tournois / matchs que vous devriez obtenir.
            attendu = lireFic("tournoisToString.txt").trim();
            trouve = infosStatsTennisToString(ist).trim();
            
            System.out.print("   Verification de la liste des tournois... ");

            if (attendu.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : la liste des tournois/matchs est "
                  + "incorrecte.");
            }
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         
         try {
            System.out.print("\n2. ist.nomsTournoisDePlusDeNbrMatchs(46)... ");
            
            tTrouve = ist.nomsTournoisDePlusDeNbrMatchs(46);
            trouve = tabToString(tTrouve);
            attendu =   "[\n" +
                        "  Australian Open\n" + 
                        "  BNP Paribas Masters\n" +
                        "  BNP Paribas Open\n" +
                        "  Citi Open\n" +  
                        "  French Open\n" + 
                        "  Internazionali BNL d'Italia\n" +
                        "  Monte Carlo Masters\n" +
                        "  Mutua Madrid Open\n" +
                        "  Open Banco Sabadell\n" +
                        "  Rogers Masters\n" +
                        "  Shanghai Masters\n" +
                        "  Sony Ericsson Open\n" +
                        "  US Open\n" +
                        "  Western & Southern Financial Group Masters\n" +
                        "  Wimbledon\n" +
                        "  Winston-Salem Open at Wake Forest University\n" +
                        "]";

            
            if (attendu.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : le tableau trouve est incorrect.");
            }
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         try {
            System.out.print("\n3. ist.nomsJoueursGagnants(\"Grand Slam\")... ");
            
            tTrouve = ist.nomsJoueursGagnants("Grand Slam");
            trouve = tabToString(tTrouve);
            
            //System.out.println(trouve);
            attendu =   "[\n" +
                        "  Djokovic N.(1)\n" +
                        "  Nadal R.(2)\n" +
                        "]";
            if (attendu.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : le tableau trouve est incorrect.");
            }
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         
         try {
            System.out.print("\n4. ist.tournoisGagnesPar(\"Medvedev D.\")... ");
            
            tTrouve = ist.tournoisGagnesPar("Medvedev D.");
            trouve = tabToString(tTrouve);
            
            //System.out.println(trouve);

            attendu =   "[\n" +
                        "  Sofia|Sofia Open|ATP250|27 matchs|Interieur|Hard|Medvedev D.(16)|Fucsovics M.(47)|2019-02-10\n" +
                        "  Cincinnati|Western & Southern Financial Group Masters|Masters 1000|55 matchs|Exterieur|Hard|Medvedev D.(8)|Goffin D.(19)|2019-08-18\n" +
                        "  St. Petersburg|St. Petersburg Open|ATP250|27 matchs|Interieur|Hard|Medvedev D.(4)|Coric B.(15)|2019-09-22\n" +
                        "  Shanghai|Shanghai Masters|Masters 1000|55 matchs|Exterieur|Hard|Medvedev D.(4)|Zverev A.(6)|2019-10-13\n" +
                        "]";
                                    
            if (attendu.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : le tableau trouve est incorrect.");
            }
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         
         try {
            System.out.print("\n5. ist.tournoisDuMois(11)... ");
            
            tabTournoisTrouv = ist.tournoisDuMois(11);
            trouve = tabToString(tabTournoisTrouv);
            
            //System.out.println(trouve);

            attendu =   "[\n" +
                        "  Paris|BNP Paribas Masters|Masters 1000|47 matchs|Interieur|Hard|Djokovic N.(1)|Shapovalov D.(28)|2019-11-03\n" +
                        "  London|Masters Cup|Masters Cup|15 matchs|Interieur|Hard|Tsitsipas S.(6)|Thiem D.(5)|2019-11-17\n" +
                        "]";
                                    
            if (attendu.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : le tableau trouve est incorrect.");
            }
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         
         try {
            System.out.print("\n6. ist.tournoisParPeriode"
               + "(LocalDate.of(2019, 8, 7), LocalDate.of(2019, 9, 10))... ");
            
            tabTournoisTrouv = ist.tournoisParPeriode(LocalDate.of(2019, 8, 7), 
               LocalDate.of(2019, 9, 10));
            trouve = tabToString(tabTournoisTrouv);

            attendu =   "[\n" +
                        "  Montreal|Rogers Masters|Masters 1000|55 matchs|Exterieur|Hard|Nadal R.(2)|Medvedev D.(9)|2019-08-11\n" +
                        "  Cincinnati|Western & Southern Financial Group Masters|Masters 1000|55 matchs|Exterieur|Hard|Medvedev D.(8)|Goffin D.(19)|2019-08-18\n" +
                        "  Winston-Salem|Winston-Salem Open at Wake Forest University|ATP250|47 matchs|Exterieur|Hard|Hurkacz H.(41)|Paire B.(30)|2019-08-24\n" +
                        "  New York|US Open|Grand Slam|127 matchs|Exterieur|Hard|Nadal R.(2)|Medvedev D.(5)|2019-09-08\n" +
                        "]";

            if (attendu.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : le tableau trouve est incorrect.");
            }
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         
         try {
            System.out.print("\n7. ist.tournoisParPeriode(null, "
               + "LocalDate.of(2019, 1, 8))... ");
            
            tabTournoisTrouv = ist.tournoisParPeriode(null, 
               LocalDate.of(2019, 1, 8));
            trouve = tabToString(tabTournoisTrouv);
            
            //System.out.println(trouve);

            
            attendu =   "[\n" +
                        "  Doha|Qatar Exxon Mobil Open|ATP250|31 matchs|Exterieur|Hard|Bautista Agut R.(24)|Berdych T.(71)|2019-01-05\n" +
                        "  Pune|Maharashtra Open|ATP250|27 matchs|Exterieur|Hard|Anderson K.(6)|Karlovic I.(100)|2019-01-05\n" +
                        "  Brisbane|Brisbane International|ATP250|27 matchs|Exterieur|Hard|Nishikori K.(9)|Medvedev D.(16)|2019-01-06\n" +
                        "]";
            
            attendu2 =  "[\n" +
                        "  Pune|Maharashtra Open|ATP250|27 matchs|Exterieur|Hard|Anderson K.(6)|Karlovic I.(100)|2019-01-05\n" +
                        "  Doha|Qatar Exxon Mobil Open|ATP250|31 matchs|Exterieur|Hard|Bautista Agut R.(24)|Berdych T.(71)|2019-01-05\n" +
                        "  Brisbane|Brisbane International|ATP250|27 matchs|Exterieur|Hard|Nishikori K.(9)|Medvedev D.(16)|2019-01-06\n" +
                        "]";

            if (attendu.equals(trouve) || attendu2.equals(trouve)) {
               System.out.println("OK");
            } else {
               System.out.println("ERREUR : le tableau trouve est incorrect.");
            }
            
            
         } catch (Exception e) {
            System.out.println("Exception inattendue : " + e.getClass());
         }
         
         
      } catch (Exception e) {
         System.out.println("Exception inattendue : " + e.getClass());
      }
   }   
      
   
   
   
   /**
    * Execution des tests.
    * @param args - aucun.
    */
   public static void main (String [] args) {
      
      testsDivers();

      finTests();
   }
   
   
}
