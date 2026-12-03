package fr.blason.classement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lot 2 « Le classement » : classer les scores du défi code avec le tri rapide (cours, chapitre 5).
 * Les méthodes renvoient de NOUVELLES listes et ne modifient jamais la liste reçue.
 * Interdit d'utiliser Collections.sort, List.sort ou les streams triés.
 */
public class TriRapide {

    /**
     * Valeurs de la liste inférieures OU ÉGALES au pivot, dans leur ordre d'origine.
     * IMPACT EQUIPE : Ewen — correction du code pour afficher le bon résultat.
     */
    public static List<Integer> petits(List<Integer> liste, int pivot) {
        List<Integer> resultat = new ArrayList<>();
        for (int valeur : liste) {
            if (valeur <= pivot) {
                resultat.add(valeur);
            }
        }
        return resultat;
    }

    /**
     * Valeurs de la liste strictement supérieures au pivot, dans leur ordre d'origine.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ewen — Ajout du code pour créer une liste des nombre supérieur au pivot.
     */
    public static List<Integer> grands(List<Integer> liste, int pivot) {
        List<Integer> grands = new ArrayList<>();
        for (int valeur : liste) {
            if (valeur > pivot) {
                grands.add(valeur);
            }
        }
        return grands;
    }

    /**
     * Nouvelle liste triée par ordre croissant (tri rapide, pivot = premier élément).
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ewen — Ajout d'un code pour afficher la liste de valeurs triée.
     */
    public static List<Integer> trier(List<Integer> liste) {
        if (liste.size() < 2) return new ArrayList<>(liste);

        int pivot = liste.get(0);
        List<Integer> reste = liste.subList(1, liste.size());
        List<Integer> resultat = new ArrayList<>(trier(petits(reste, pivot)));
        resultat.add(pivot);
        resultat.addAll(trier(grands(reste, pivot)));
        return resultat;
    }

    /**
     * Médiane des scores : la valeur du milieu de la liste triée ; avec un nombre pair de scores, la moyenne des
     * deux valeurs du milieu ; 0 si la liste est vide.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ewen — Ajout d'un code pour montrer la valeur médiane sur des listes pair et impair.
     */
    public static double mediane(List<Integer> scores) {
        if (scores.size() < 2) return 0;

        int pivot = scores.get(0);
        List<Integer> reste = scores.subList(1, scores.size());
        List<Integer> resultat = new ArrayList<>(trier(petits(reste, pivot)));
        resultat.add(pivot);
        resultat.addAll(trier(grands(reste, pivot)));

        double mediane = 0;
        if (scores.size() % 2 == 0) {
            mediane = (double) (resultat.get(scores.size() / 2) + resultat.get(scores.size() / 2 - 1)) / 2;
            return mediane;
        } else {
            mediane = resultat.get(scores.size() / 2);
            return mediane;
        }
    }

    /**
     * Les n meilleurs scores, du plus grand au plus petit (tous les scores s'il y en a moins de n).
     * À COMPLÉTER.
     */
    public static List<Integer> podium(List<Integer> scores, int n) {
        List<Integer> podium = new ArrayList<>();
        scores = trier(scores);

        if (n == 0) {
            return List.of();
        } else if (scores.size() < 3) {
            for (int valeur : scores) {
                if (podium.size() < 3) {
                    if (!podium.contains(valeur))
                        podium.add(valeur);
                }
            }
            int temp = podium.get(0);
            podium.set(0, podium.get(1));
            podium.set(1, temp);

            return podium;
        } else {
            for (int valeur : scores) {
                if (valeur >= mediane(scores) && podium.size() < 3) {
                    if (!podium.contains(valeur))
                        podium.add(valeur);
                }
            }

            int temp = podium.get(0);
            podium.set(0, podium.get(2));
            podium.set(2, temp);

            return podium;
        }

    }
}
