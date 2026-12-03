package fr.blason.classement;

import java.util.Arrays;

/**
 * Lot 2 « Le classement » : classer les moyennes pour le jury, avec le tri par sélection écrit à la main
 * (cours, chapitre 2). Interdit d'utiliser Arrays.sort ou tout autre tri tout fait.
 */
public class TriSelection {

    /**
     * Indice de la plus petite valeur du tableau, en cherchant à partir de l'indice debut.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ewen — Ajout du code pour trouver me nombre le plus petit de la liste.
     */
    public static int indiceDuMinimum(double[] tableau, int debut) {
        int indiceMin = debut;
        for (int i = debut + 1; i < tableau.length; i++) {
            if (tableau[i] < tableau[indiceMin]) {
                indiceMin = i;
            }
        }
        return indiceMin;
    }

    /**
     * Échange le contenu des cases i et j.
     * IMPACT EQUIPE : Ewen - correction du code d'échange de 2 valeurs.
     */
    public static void echanger(double[] tableau, int i, int j) {
        double temporaire = tableau[i];
        tableau[i] = tableau[j];
        tableau[j] = temporaire;
    }

    /**
     * Trie le tableau par ordre croissant, sur place (tri par sélection).
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ewen - ajout du code pour trier le tableau par ordre croissant.
     */
    public static void trierCroissant(double[] tableau) {
        for (int i = 0; i < tableau.length; i++) {
            int min = indiceDuMinimum(tableau, i);
            echanger(tableau, i, min);
        }
    }


    /**
     * NOUVEAU tableau trié par ordre décroissant (la meilleure moyenne d'abord) ; le tableau reçu n'est pas modifié.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ewen - ajout du code de classement de valeurs décroissant.
     */
    public static double[] classementDecroissant(double[] moyennes) {
        /**for (int i = moyennes.length - 1; i > 0; i--) {
        *    int min = indiceDuMinimum(moyennes, i);
        *    echanger(moyennes, min, i);
        *}
        return moyennes;*/

        double[] copie = moyennes.clone();
        for (int i = copie.length - 1; i > 0; i--) {
            int min = 0;
            for (int j = 1; j <= i; j++) {
                if (copie[j] < copie[min]) {
                    min = j;
                }
            }
            double temp = copie[min];
            copie[min] = copie[i];
            copie[i] = temp;
        }
        return copie;
    }
}
