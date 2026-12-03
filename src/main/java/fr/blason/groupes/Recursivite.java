package fr.blason.groupes;

/**
 * Lot 3 « Les groupes » : petits calculs pour l'organisation de la journée, tous RÉCURSIFS (cours, chapitre 3).
 * Règle : aucune boucle (for, while) dans ce fichier.
 */
public class Recursivite {

    /** Compte à rebours de l'ouverture des portes : « 3 2 1 Ouverture ! » pour n = 3 (fourni, à prendre pour modèle). */
    public static String compteARebours(int n) {
        if (n == 0) {
            return "Ouverture !";
        }
        return n + " " + compteARebours(n - 1);
    }

    /**
     * Somme des cases du tableau à partir de l'indice debut ; 0 s'il ne reste plus de case.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ethan Wecksteen — La somme des entiers d'un tableau en récursivité
     */
    public static int somme(int[] tableau, int debut) {
        /** Cas de base : si l'indice du debut est sur le dernier indice ou en dehors du
         *tableau alors on renvoit zéro */
        if (debut >= tableau.length) {
            return 0;
        }
        /** Appel récursif : on renvoit la valeur du tableau à l'indice debut qu'on
         * ajoute à l'appel récursif à l'indice debut + 1 */
        return tableau[debut] + somme(tableau, debut + 1);
    }

    /**
     * Somme des cases avec une boucle (ajoutée par Kevin : « la récursivité, ça me donne mal à la tête »).
     */
    public static int sommeAvecBoucle(int[] tableau) {
        int total = 0;
        for (int valeur : tableau) {
            total = total + valeur;
        }
        return total;
    }

    /**
     * base à la puissance exposant (exposant positif ou nul) : 2 puissance 10 = 1024.
     * IMPACT EQUIPE : Ethan Wecksteen — Modification du return 0 par return 1 car sinon le résultat est toujours null
     */
    public static long puissance(int base, int exposant) {
        /** Cas de base : si l'exposant est égale à zéro on renvoit 1 */
        if (exposant == 0) {
            return 1;
        }
        /** Appel récursif : on renvoit la base multiplié par l'appel à la fonction
         * puissance à l'exposant - 1 */
        return base * puissance(base, exposant - 1);
    }

    /**
     * Plus grande valeur du tableau à partir de l'indice debut (il reste au moins une case).
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ethan Wecksteen — maximum du tableau en recursive
     */
    public static int maximum(int[] tableau, int debut) {
        /** Cas de base : si l'indice du debut est sur le dernier indice ou en dehors du
         *tableau alors on renvoit zéro */
        if(debut >= tableau.length) return 0;
        /** Si l'indice du début est égale à la taille du tableau moins 1 , on renvoit
         * le tableau à l'indice debut */
        if (debut == tableau.length - 1) {
            return tableau[debut];
        }
        /** Appel récursif : sinon on renvoie le maximum avec math.max entre la valeur
         * du tableau à l'indice debut et le résultat de la fonction maximum du tableau
         * avec debut + 1 */
        return Math.max(tableau[debut], maximum(tableau, debut + 1));
    }
    /**
     * Nombre de fois où la valeur apparaît dans le tableau, à partir de l'indice debut.
     * À COMPLÉTER.
     * IMPACT EQUIPE : Ethan Wecksteen — Compter le nombre d'occurence d'une valeur dans un tableau.
     */
    public static int compterOccurrences(int[] tableau, int debut, int valeur) {
        /** Cas de base : si l'indice du debut est sur le dernier indice ou en dehors du
         *tableau alors on renvoit zéro*/
        if (debut >= tableau.length) return 0;
        /** Appel récursif : si la valeur du tableau à l'indice debut est égale à l'entier
         * valeur qui est recherché , on renvoit 1 auquel on ajoute le résultat
         * de l'appel récursif de la fonction avec debut + 1 */
        if (tableau[debut]==valeur) return 1 + compterOccurrences(tableau,debut+1,valeur);
        /** Sinon cela veut dire que la valeur du tableau à l'indice début n'est pas égale
         * à la valeur recherché donc on rappelle la fonction avec début + 1 */
        else return compterOccurrences(tableau , debut+1 , valeur );
    }
}
