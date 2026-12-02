package fr.blason.trajets;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.*;

/**
 * Lot 4 « Les trajets » : guider les visiteurs dans l'école avec le parcours en largeur (cours, chapitre 6).
 * Le plan est un graphe : pour chaque salle, la liste des salles voisines (une porte entre les deux).
 */
public class PlanEcole {

    /** Salles voisines d'une salle ; liste vide si la salle n'est pas dans le plan (fourni).*/
    public static List<String> voisines(Map<String, List<String>> plan, String salle) {
        return plan.getOrDefault(salle, List.of());
    }


    /**
     * Existe-t-il un chemin de depart à arrivee, en passant par autant de salles que nécessaire ?
     * IMPACT EQUIPE MATTEO : Cela permet de suivre le chemin aussi loin que nécessaire : voisine de la voisine de la voisine…
     */
    public static boolean existeChemin(Map<String, List<String>> plan, String depart, String arrivee) {
        return existeChemin(plan, depart, arrivee, new HashSet<>());
    }

    private static boolean existeChemin(Map<String, List<String>> plan, String courante,
                                        String arrivee, Set<String> visitees) {
        if (courante.equals(arrivee)) {
            return true;
        }
        if (!visitees.add(courante)) {   // déjà explorée : on évite la boucle
            return false;
        }
        for (String voisine : voisines(plan, courante)) {
            if (existeChemin(plan, voisine, arrivee, visitees)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Nombre minimal de portes à franchir de depart à arrivee ; -1 s'il n'existe aucun chemin.
     * À COMPLÉTER.
     * IMPACT EQUIPE MATTEO : Je part du départ avec une distance de 0.
     * Je regarde les voisines : elles sont à +1 porte. Puis les voisines des voisines : +2, etc. (c'est la file qui garantit l'ordre « les plus proches d'abord »).
     * Dès que je  tombe sur l'arrivée, je renvoie sa distance. Si j'ai tout exploré sans la trouver : -1.
     */
    public static int distance(Map<String, List<String>> plan, String depart, String arrivee) {
        Map<String, Integer> dist = new HashMap<>();
        Deque<String> afaire = new ArrayDeque<>();

        dist.put(depart, 0);
        afaire.add(depart);

        while (!afaire.isEmpty()) {
            String courante = afaire.poll();

            if (courante.equals(arrivee)) {
                return dist.get(courante);
            }

            for (String voisine : voisines(plan, courante)) {
                if (!dist.containsKey(voisine)) {
                    dist.put(voisine, dist.get(courante) + 1);
                    afaire.add(voisine);
                }
            }
        }
        return -1;
    }

    /**
     * Parcours « en profondeur » : fonce le plus loin possible dans une direction avant de revenir (essai de Kevin
     * pour le plan, mais il ne donne pas le chemin le plus court).
     */
    public static Set<String> parcoursEnProfondeur(Map<String, List<String>> plan, String salle, Set<String> visitees) {
        visitees.add(salle);
        for (String voisine : voisines(plan, salle)) {
            if (!visitees.contains(voisine)) {
                parcoursEnProfondeur(plan, voisine, visitees);
            }
        }
        return new HashSet<>(visitees);
    }

    /**
     * Salles traversées par le chemin le plus court, de depart à arrivee compris ; liste vide si aucun chemin.
     * À COMPLÉTER.
     * IMPACT EQUIPE MATTEO : C'est le même parcours en largeur que pour distance,
     * mais au lieu de retenir la distance de chaque salle, je retient d'où on vient (la salle « parente »).
     * Une fois l'arrivée atteinte, je remonte de parent en parent jusqu'au départ pour reconstruire le chemin.
     */
    public static List<String> chemin(Map<String, List<String>> plan, String depart, String arrivee) {
        Map<String, String> parent = new HashMap<>();
        Deque<String> afaire = new ArrayDeque<>();

        parent.put(depart, null);
        afaire.add(depart);

        while (!afaire.isEmpty()) {
            String courante = afaire.poll();

            if (courante.equals(arrivee)) {
                List<String> resultat = new ArrayList<>();
                String s = arrivee;
                while (s != null) {
                    resultat.add(s);
                    s = parent.get(s);
                }
                Collections.reverse(resultat);
                return resultat;
            }

            for (String voisine : voisines(plan, courante)) {
                if (!parent.containsKey(voisine)) {
                    parent.put(voisine, courante);
                    afaire.add(voisine);
                }
            }
        }
        return new ArrayList<>();
    }

    /**
     * Nombre de salles (le départ non compris) que l'on atteint en franchissant au plus maxPortes portes.
     * À COMPLÉTER.
     * C'est encore le même parcours en largeur que pour distance : je calcule la distance de chaque salle depuis le départ.
     * Cette fois, je ne cherche pas une salle précise : je compte toutes les salles dont la distance est au plus maxPortes.
     */
    public static int nombreDeSallesProches(Map<String, List<String>> plan, String depart, int maxPortes) {
        Map<String, Integer> dist = new HashMap<>();
        Deque<String> afaire = new ArrayDeque<>();

        dist.put(depart, 0);
        afaire.add(depart);

        while (!afaire.isEmpty()) {
            String courante = afaire.poll();

            if (dist.get(courante) == maxPortes) {
                continue;   // trop loin pour aller plus loin, on n'explore pas ses voisines
            }

            for (String voisine : voisines(plan, courante)) {
                if (!dist.containsKey(voisine)) {
                    dist.put(voisine, dist.get(courante) + 1);
                    afaire.add(voisine);
                }
            }
        }
        return dist.size() - 1;   // on retire le départ
    }
}
