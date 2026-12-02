package fr.blason.trajets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Lot 4 « Les trajets » : le trajet le plus rapide du car pour la sortie, avec l'algorithme de Dijkstra
 * (cours, chapitre 7). routes.get("École").get("Gare") vaut la durée en minutes de la route École → Gare.
 */
public class Itineraire {

    /**
     * Parmi les villes non traitées dont la durée est connue, celle qui a la PLUS PETITE durée ; null si aucune.
     * IMPACT EQUIPE Matteo : l'erreur est : durees.get(ville) > durees.get(meilleure) le vrai resultat est :  durees.get(ville) < durees.get(meilleure)
     */
    public static String plusProche(Map<String, Integer> durees, Set<String> traitees) {
        String meilleure = null;
        for (String ville : durees.keySet()) {
            if (!traitees.contains(ville)
                    && (meilleure == null || durees.get(ville) < durees.get(meilleure))) {
                meilleure = ville;
            }
        }
        return meilleure;
    }

    /**
     * Durée minimale (en minutes) de depart à chaque ville atteignable, depart compris (0).
     * À COMPLÉTER.
     */
    public static Map<String, Integer> durees(Map<String, Map<String, Integer>> routes, String depart) {
        return new HashMap<>();
    }


    /**
     * Villes du trajet le plus rapide, de depart à arrivee compris ; liste vide si l'arrivée est inatteignable.
     * À COMPLÉTER.
     */
    public static List<String> itineraire(Map<String, Map<String, Integer>> routes, String depart, String arrivee) {
        return new ArrayList<>();
    }

    /**
     * Durée totale d'un trajet donné ville par ville ; -1 si une des routes n'existe pas ; 0 pour 0 ou 1 ville.
     * À COMPLÉTER.
     */
    public static int dureeTotale(Map<String, Map<String, Integer>> routes, List<String> villes) {
        return 0;
    }
}
