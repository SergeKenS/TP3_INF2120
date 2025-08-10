import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Cette classe modélise la liste des tournois de tennis
 * ayant eu lieu au cours d'une année, et fournit des méthodes permettant
 * d'obtenir des informations ou statistiques concernant ces tournois.
 *
 * @author KENFACK GUESSOP JUNIOR SERGES (KENJ22299603)
 * @version 1.0
 */
public class InfosStatsTennis {

    // Constantes de classe
    private static final String SEP_CSV = ";";
    private static final int RANG_INCONNU = -1;
    private static final String COURT_OUTDOOR = "Outdoor";
    private static final String ROUND_FINAL = "The Final";

    // Comparateurs reutilisables
    private static final Comparator<TournoiTennis> COMP_PAR_DATE =
            Comparator.comparing(TournoiTennis::getDateFinale);
    private static final Comparator<String> COMP_NOMS_IGNORE_CASE =
            String.CASE_INSENSITIVE_ORDER;

    // Attribut d'instance
    private List<TournoiTennis> tournois;

    /**
     * Construit un objet InfosStatsTennis en lisant les matchs contenus dans
     * le fichier donné en paramètre et en construisant la liste des tournois.
     *
     * @param cheminFic le chemin du fichier CSV qui contient la liste des
     *                  matchs de tous les tournois d'une année
     */
    public InfosStatsTennis(String cheminFic) {
        tournois = new ArrayList<>();
        if (cheminFic != null) {
            try {
                // Lire toutes les lignes du fichier
                List<String> lignes = Files.readAllLines(Paths.get(cheminFic));
                if (!lignes.isEmpty()) {
                    // Ignorer la premiere ligne et traiter les donnees
                    // Grouper d'abord par tournoi, puis utiliser map pour transformer
                    Map<String, List<String>> groupesParTournoi;

                    groupesParTournoi = lignes.stream()
                            .skip(1) // Ignorer l'en-tête
                            .filter(ligne -> !ligne.trim().isEmpty())
                            .collect(Collectors.groupingBy(this::extraireCleTournoi,
                                    () -> new LinkedHashMap<>(), // Préserver l'ordre
                                    Collectors.toList()));
                    // Utiliser map pour transformer chaque groupe en TournoiTennis
                    tournois = groupesParTournoi.values().stream()
                            .map(this::creerTournoiAPartirDesMatchs)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());
                }
            } catch (IOException | SecurityException e) {
                // S'il y a erreur de lecture, la liste reste vide
                tournois = new ArrayList<>();
            }
        }
    }

    /**
     * Extrait l'ID unique du tournoi à partir d'une ligne CSV.
     *
     * @param ligne une ligne du fichier CSV représentant un match
     * @return l'ID unique du tournoi (colonne tourney_id)
     */
    private String extraireCleTournoi(String ligne) {
        String[] champs = ligne.split(SEP_CSV);
        if (champs.length > 24) {
            return champs[24].trim(); // tourney_id
        }
        if (champs.length >= 2) {
            return champs[0].trim() + "|" + champs[1].trim();
        }
        return ligne;
    }

    /**
     * Crée un objet TournoiTennis à partir d'une liste de lignes représentant
     * les matchs de ce tournoi.
     *
     * @param lignesMatchs liste des lignes CSV representant les matchs du tournoi
     * @return un objet TournoiTennis construit a partir des donnees
     */
    private TournoiTennis creerTournoiAPartirDesMatchs(List<String> lignesMatchs) {
        if (lignesMatchs.isEmpty()) {
            return null;
        }
        String premiereLigne;
        String[] champs;
        String lieu;
        String nom;
        String type;
        boolean exterieur;
        String surface;
        LocalDate dateFinale;
        TournoiTennis tournoi;
        List<MatchTennis> matchs;
        // Utiliser le premier match pour extraire les infos du tournoi
        premiereLigne = lignesMatchs.get(0);
        champs = premiereLigne.split(SEP_CSV);

        lieu = champs[0].trim();
        nom = champs[1].trim();
        type = champs[3].trim();
        exterieur = COURT_OUTDOOR.equalsIgnoreCase(champs[4].trim());
        surface = champs[5].trim();
        // Trouver la date de la finale
        dateFinale = extraireDateFinale(lignesMatchs);
        // Creer le tournoi
        tournoi = new TournoiTennis(lieu, nom, type, exterieur, surface, dateFinale);
        // Creer la liste des matchs
        matchs = lignesMatchs.stream()
                .map(this::creerMatchAPartirDeLigne)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        tournoi.setMatchs(matchs);
        return tournoi;
    }

    /**
     * Extrait la date de la finale d'un tournoi a partir des lignes de matchs.
     *
     * @param lignesMatchs liste des lignes CSV representant les matchs du tournoi
     * @return la date de la finale ou une date par defaut si non trouver
     */
    private LocalDate extraireDateFinale(List<String> lignesMatchs) {
        LocalDate dateFinale;
        String ligne;
        String[] champsMatch;
        dateFinale = null;

        // Chercher le match "The Final"
        for (int i = 0; i < lignesMatchs.size(); i++) {
            ligne = lignesMatchs.get(i);
            champsMatch = ligne.split(SEP_CSV);

            if (champsMatch.length > 6 && ROUND_FINAL.equalsIgnoreCase(champsMatch[6].trim())) {
                try {
                    dateFinale = LocalDate.parse(champsMatch[2].trim());
                    break;
                } catch (DateTimeParseException e) {}
            }
        }
        // Si pas de finale trouver, on prend la derniere date
        if (dateFinale == null && !lignesMatchs.isEmpty()) {
            dateFinale = extraireDateParDefaut(lignesMatchs);
        }
        return dateFinale;
    }

    /**
     * Extrait une date par défaut à partir de la dernière ligne de matchs.
     *
     * @param lignesMatchs liste des lignes CSV représentant les matchs du tournoi
     * @return une date extraite ou une date par défaut
     */
    private LocalDate extraireDateParDefaut(List<String> lignesMatchs) {
        String derniereLigne;
        String[] champsMatch;
        LocalDate dateDefaut;

        derniereLigne = lignesMatchs.get(lignesMatchs.size() - 1);
        champsMatch = derniereLigne.split(SEP_CSV);
        try {
            dateDefaut = LocalDate.parse(champsMatch[2].trim());
        } catch (DateTimeParseException e) {
            dateDefaut = LocalDate.of(2019, 1, 1); // la date par defaut
        }

        return dateDefaut;
    }

    /**
     * Crée un objet MatchTennis à partir d'une ligne CSV.
     *
     * @param ligne une ligne du fichier CSV représentant un match
     * @return un objet MatchTennis ou null si erreur
     */
    private MatchTennis creerMatchAPartirDeLigne(String ligne) {
        String[] champs;
        String tour;
        String gagnant;
        String perdant;
        int rangGagnant;
        int rangPerdant;

        champs = ligne.split(SEP_CSV);
        if (champs.length < 12) {
            return null;
        }

        try {
            tour = champs[6].trim();
            gagnant = champs[8].trim();
            perdant = champs[9].trim();
            rangGagnant = parseRang(champs[10].trim());
            rangPerdant = parseRang(champs[11].trim());
            return new MatchTennis(tour, gagnant, perdant, rangGagnant, rangPerdant);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Parse un rang depuis une chaîne, retourne -1 si invalide ou vide.
     *
     * @param rangStr la chaîne représentant le rang
     * @return le rang parsé ou -1 si invalide
     */
    private int parseRang(String rangStr) {
        int rang;

        if (rangStr == null || rangStr.trim().isEmpty() || "".equals(rangStr.trim())) {
            return RANG_INCONNU;
        }
        try {
            rang = Integer.parseInt(rangStr.trim());
            return rang > 0 ? rang : RANG_INCONNU;
        } catch (NumberFormatException e) {
            return RANG_INCONNU;
        }
    }

    /**
     * Obtient un stream à partir de la liste tournois et execute les traitements
     * specifiés sur ce stream.
     *
     * @param filtre predicat qui permet de filtrer les tournois
     * @param ordonnanceur comparateur qui permet d'ordonner les tournois
     * @param toString fonction qui permet de transformer un TournoiTennis en String
     * @return un tableau de String contenant les element du stream final
     * @throws NullPointerException si ordonnanceur ou toString est null
     */
    public String[] selectionnerInfos(Predicate<TournoiTennis> filtre,
                                      Comparator<TournoiTennis> ordonnanceur,
                                      Function<TournoiTennis, String> toString) {

        Stream<TournoiTennis> stream;
        Stream<String> stringStream;

        if (ordonnanceur == null || toString == null) {
            throw new NullPointerException();
        }

        stream = tournois.stream();
        // On fait un filtre si filtre non null
        if (filtre != null) {
            stream = stream.filter(filtre);
        }
        // On fait un trie
        stream = stream.sorted(ordonnanceur);
        // On transforme en String
        stringStream = stream.map(toString);
        // Ici on eliminer les doublons
        stringStream = stringStream.distinct();
        // On obtient le tableau de longueur minimale
        return stringStream.toArray(String[]::new);
    }

    /**
     * Retourne un tableau contenant les noms de tous les tournois qui comptent
     * plus de nbrMatchs matchs.
     *
     * @param nbrMatchs borne minimale non incluse pour le nombre de matchs
     * @return tableau des noms des tournois, trir alphabetiquement sans doublons
     */
    public String[] nomsTournoisDePlusDeNbrMatchs(int nbrMatchs) {
        return selectionnerInfos(
                tournoi -> tournoi.getNbrMatchs() > nbrMatchs,
                Comparator.comparing(TournoiTennis::getNom, COMP_NOMS_IGNORE_CASE),
                TournoiTennis::getNom
        );
    }

    /**
     * Retourne un tableau contenant les noms des joueurs et leur rang qui ont
     * gagné au moins un tournoi de type typeTournoi.
     *
     * @param typeTournoi le type de tournoi dont on veut les gagnants
     * @return tableau des noms et rangs des gagnants, trier par rang
     */
    public String[] nomsJoueursGagnants(String typeTournoi) {
        Predicate<TournoiTennis> filtre;
        Comparator<TournoiTennis> compRang;

        filtre = null;

        if (typeTournoi != null) {
            filtre = tournoi -> typeTournoi.equalsIgnoreCase(tournoi.getType());
        }

        // Comparateur special pour gerer les rangs -1
        compRang = (t1, t2) -> {
            int rang1 = t1.getMatchFinal().getRangGagnant();
            int rang2 = t2.getMatchFinal().getRangGagnant();

            // Les rangs -1 (inconnus) vont à la fin
            if (rang1 == RANG_INCONNU && rang2 == RANG_INCONNU) return 0;
            if (rang1 == RANG_INCONNU) return 1;
            if (rang2 == RANG_INCONNU) return -1;

            return Integer.compare(rang1, rang2);
        };

        return selectionnerInfos(filtre, compRang, TournoiTennis::getNomEtRangGagnant);
    }

    /**
     * Retourne un tableau contenant tous les tournois gagnés par le joueur nomJoueur.
     *
     * @param nomJoueur le nom du joueur dont on veut la liste des tournois gagnes
     * @return tableau des tournois gagnés, trié par date de finale
     * @throws NullPointerException si nomJoueur est null
     */
    public String[] tournoisGagnesPar(String nomJoueur) {
        if (nomJoueur == null) {
            throw new NullPointerException();
        }

        return selectionnerInfos(
                tournoi -> nomJoueur.equalsIgnoreCase(tournoi.getMatchFinal().getGagnant()),
                COMP_PAR_DATE,
                TournoiTennis::toString
        );
    }

    /**
     * Retourne un tableau contenant tous les tournois ayant lieu dans le mois donner.
     *
     * @param mois le mois (entre 1 et 12) pour lequel on veut tous les tournois
     * @return tableau des tournois du mois, trier par date de finale
     * @throws NoSuchElementException si le mois n,est pas entre 1 et 12
     */
    public TournoiTennis[] tournoisDuMois(int mois) {
        if (mois < 1 || mois > 12) {
            throw new NoSuchElementException();
        }

        return tournois.stream()
                .filter(tournoi -> tournoi.getDateFinale().getMonthValue() == mois)
                .sorted(COMP_PAR_DATE)
                .toArray(TournoiTennis[]::new);
    }

    /**
     * Retourne un tableau contenant tous les tournois dont la date du match de la
     * finale se trouve dans la periode donnee.
     *
     * @param dateDebut date de début de la periode recherchée
     * @param dateFin date de fin de la periode recherché
     * @return tableau des tournois de la periode, trier par date de finale
     * @throws NoSuchElementException si les dates sont invalides
     */
    public TournoiTennis[] tournoisParPeriode(LocalDate dateDebut, LocalDate dateFin) {
        // Vérifications des paramètres
        if ((dateDebut == null && dateFin == null) ||
                (dateDebut != null && dateFin != null && dateDebut.isAfter(dateFin))) {
            throw new NoSuchElementException();
        }

        return tournois.stream()
                .filter(tournoi -> {
                    LocalDate dateFinale;
                    boolean apresDebut;
                    boolean avantFin;

                    dateFinale = tournoi.getDateFinale();
                    apresDebut = (dateDebut == null) || !dateFinale.isBefore(dateDebut);
                    avantFin = (dateFin == null) || !dateFinale.isAfter(dateFin);

                    return apresDebut && avantFin;
                })
                .sorted(COMP_PAR_DATE)
                .toArray(TournoiTennis[]::new);
    }
}