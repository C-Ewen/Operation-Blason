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
        /** Cas de base si b vaut zéro on renvoit a */
        if (b == 0) {
            return a;
        }
        /** Sinon on rapelle de façon récursive pgcd de b et du reste de la division de a par b*/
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
     * IMPACT EQUIPE : Ethan Wecksteen — code du calcul de la taille pour toutes
     * les équipes
     */
    public static int tailleDesGroupes(int[] effectifs) {
        /** On initialise l'entier taille à zéro*/
        int taille = 0;
        /** Si la taille de l'effectif est de 1 élément on renvoit le premier élément
         * de l'effectif */
        if (effectifs.length == 1) return effectifs[0] ;
        /** On fait une boucle pour parcourir les valeurs de l'effectif jusqu'à avoir
         * fait tous le tableau*/
        for (int i = 0; i < effectifs.length; i++) {
            /** Si i vos zéro c'est à dire que le tableau est vide ou entièrement visité*/
            if (i == 0) {
                /** Donc taille est égale au pgcd des effectifs dans le tableau
                 * au crochet i et du tableau au crochet i+1 */
                taille = pgcd(effectifs[i], effectifs[i + 1]);
                /** Sinon la taille est égale au pgcd de la taille et de l'effectif
                 *au crochet i*/
            } else taille = pgcd(taille, effectifs[i]);
        }
        /** Enfin on renvoit la taille des groupes */
        return taille;
    }
    /**
     * Nombre total de groupes formés avec cette taille de groupe ; 0 si le tableau est vide.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ethan Wecksteen — calcul du nombre de groupes
     */
    public static int nombreDeGroupes(int[] effectifs) {
        /** Si l'effectif est vide on renvoit zéro*/
        if (effectifs.length == 0) return 0;
        /** Sinon on initialise un entier total à zéro*/
        int total = 0 ;
        /** On parcourt les groupes dans l'effectif */
        for(int groupe : effectifs) {
            /** On ajoute le nombre de personnes présente dans chaque groupe au total */
            total += groupe ;
        }
        /** On renvoie le résultat de la division du total par la taille des groupes
         * ce qui nous donne le nombre de groupes de la taille calculé dans la fonction
         * précédente . */
        return total/tailleDesGroupes(effectifs);
    }

    /**
     * PPCM de deux entiers positifs : le plus petit nombre multiple des deux. Deux ateliers qui reviennent tous
     * les a et tous les b jours retombent le même jour tous les PPCM(a, b) jours.
     * IMPACT EQUIPE : Ethan Wecksteen — calcul du plus petit multible commun
     */
    public static int ppcm(int a, int b) {
        /** Si un des deux nombres vaut zéro on renvoit zéro*/
        if (a == 0 || b == 0) return 0;
        /** Sinon on renvoit le résultat du calcul de ppcm*/
        return (a / pgcd(a, b)) * b;
    }
}
