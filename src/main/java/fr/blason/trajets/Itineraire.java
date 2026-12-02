package fr.blason.trajets;

import java.util.*;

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
     * IMPACT EQUIPE MATTEO : Il s'agit de l'algorithme de Dijkstra, et plusProche en est la brique centrale. Avec ajout de l'import : java.util.*
     */
    public static Map<String, Integer> durees(Map<String, Map<String, Integer>> routes, String depart) {
        Map<String, Integer> durees = new HashMap<>();
        Set<String> traitees = new HashSet<>();
        durees.put(depart, 0);

        String courante = plusProche(durees, traitees);
        while (courante != null) {
            traitees.add(courante);

            if (routes.containsKey(courante)) {
                for (String voisine : routes.get(courante).keySet()) {
                    int candidate = durees.get(courante) + routes.get(courante).get(voisine);
                    if (!durees.containsKey(voisine) || candidate < durees.get(voisine)) {
                        durees.put(voisine, candidate);
                    }
                }
            }
            courante = plusProche(durees, traitees);
        }
        return durees;
    }

    /**
     * Itinéraire « au hasard » : prend à chaque ville la première route venue (proposé par Kevin au chauffeur,
     * qui a refusé).
     */
    public static List<String> itineraireAuHasard(Map<String, Map<String, Integer>> routes, String depart, String arrivee) {
        List<String> trajet = new ArrayList<>();
        String ville = depart;
        trajet.add(ville);
        while (!ville.equals(arrivee) && !routes.getOrDefault(ville, Map.of()).isEmpty() && trajet.size() < 20) {
            ville = routes.get(ville).keySet().iterator().next();
            trajet.add(ville);
        }
        return trajet;
    }

    /**
     * Villes du trajet le plus rapide, de depart à arrivee compris ; liste vide si l'arrivée est inatteignable.
     * À COMPLÉTER.
     * IMPACT EQUIPE MATTEO : Je réutilise durees et je remonte le chemin à l'envers, de l'arrivée vers le départ.
     */
    public static List<String> itineraire(Map<String, Map<String, Integer>> routes, String depart, String arrivee) {
        Map<String, Integer> durees = durees(routes, depart);

        // Arrivée inatteignable : liste vide
        if (!durees.containsKey(arrivee)) {
            return new ArrayList<>();
        }

        List<String> chemin = new ArrayList<>();
        String courante = arrivee;
        chemin.add(courante);

        while (!courante.equals(depart)) {
            for (String precedente : routes.keySet()) {
                if (durees.containsKey(precedente)
                        && routes.get(precedente).containsKey(courante)
                        && durees.get(precedente) + routes.get(precedente).get(courante) == durees.get(courante)) {
                    courante = precedente;
                    chemin.add(courante);
                    break;
                }
            }
        }

        Collections.reverse(chemin);
        return chemin;
    }


    /**
     * Durée totale d'un trajet donné ville par ville ; -1 si une des routes n'existe pas ; 0 pour 0 ou 1 ville.
     * À COMPLÉTER.
     * IMPACT EQUIPE MATTEO : j'additionne simplement la durée de chaque route entre deux villes consécutives.
     */
    public static int dureeTotale(Map<String, Map<String, Integer>> routes, List<String> villes) {
        int total = 0;

        for (int i = 0; i < villes.size() - 1; i++) {
            String a = villes.get(i);
            String b = villes.get(i + 1);

            if (!routes.containsKey(a) || !routes.get(a).containsKey(b)) {
                return -1;
            }
            total += routes.get(a).get(b);
        }
        return total;
    }
}
