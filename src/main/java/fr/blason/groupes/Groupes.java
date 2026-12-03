package fr.blason.groupes;

/**
 * Lot 3 « Les groupes » : former les groupes du projet commun entre promotions avec l'algorithme d'Euclide
 * (cours, chapitre 4). Tous les groupes ont la même taille, la plus grande possible, sans mélanger les promotions.
 */
public class Groupes {

    /**
     * PGCD de deux entiers positifs, version RÉCURSIVE de l'algorithme d'Euclide (aucune boucle).
     * IMPACT EQUIPE : Ethan Wecksteen — modification du return b par un return a pour faire fonctionner le pgcd.
     */
    public static int pgcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return pgcd(b, a % b);
    }

    /**
     * PGCD « à l'ancienne » : essaie tous les diviseurs en partant du plus petit des deux nombres (écrit par Kevin
     * avant d'avoir entendu parler d'Euclide).
     */
    public static int pgcdLent(int a, int b) {
        for (int diviseur = Math.min(a, b); diviseur > 1; diviseur--) {
            if (a % diviseur == 0 && b % diviseur == 0) {
                return diviseur;
            }
        }
        return 1;
    }

    /**
     * Taille des groupes pour toutes les promotions : le PGCD de tous les effectifs ; 0 si le tableau est vide.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ethan Wecksteen — code du calcul de la taille pour toutes les équipes
     */
    public static int tailleDesGroupes(int[] effectifs) {
        int taille = 0;
        if (effectifs.length == 1) return effectifs[0] ;
        for (int i = 0; i < effectifs.length; i++) {
            if (i == 0) {
                taille = pgcd(effectifs[i], effectifs[i + 1]);
            } else taille = pgcd(taille, effectifs[i]);
        }
        return taille;
    }
    /**
     * Nombre total de groupes formés avec cette taille de groupe ; 0 si le tableau est vide.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ethan Wecksteen — calcul du nombre de groupes
     */
    public static int nombreDeGroupes(int[] effectifs) {
        if (effectifs.length == 0) return 0;
        int total = 0 ;
        int nb_groupe = 0 ;
        for(int groupe : effectifs) {
            total += groupe ;
        }
        return total/tailleDesGroupes(effectifs);
    }

    /**
     * PPCM de deux entiers positifs : le plus petit nombre multiple des deux. Deux ateliers qui reviennent tous
     * les a et tous les b jours retombent le même jour tous les PPCM(a, b) jours.
     * IMPACT EQUIPE : Ethan Wecksteen — calcul du plus petit multible commun
     */
    public static int ppcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return (a / pgcd(a, b)) * b;
    }
}
