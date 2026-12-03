package fr.blason.jury;

/**
 * Lot 1 « Le jury » : statistiques des notes, pour les résultats annoncés par Delphine (cours, chapitre 0).
 */
public class Statistiques {

    /**
     * Moyenne des notes ; 0 si le tableau est vide.
     */

    /**
     *IMPACT EQUIPE:djeneba - — somme dans un double et tableau vide traité avant la division.
     * j'ai créer la variable double pour stocker la moyenne , j'ai changer le type de somme c'était int,j'ai ajouter la condition if (notes.length == 0) {
     *             return 0; enfin j'ai afficher la moyenne avec la bonne formule  moyenne = somme / notes.length;
     *             return moyenne;.
     */



    public static double moyenne(double[] notes) {
        double moyenne;
        double somme = 0;
        if (notes.length == 0) {
            return 0;
        } else {
            for (int i = 0; i < notes.length; i++) {
                somme += notes[i];
            }
            moyenne = somme / notes.length;
            return moyenne;
        }
    }
    /**
     * Plus haute note du tableau ; 0 si le tableau est vide.
     */

        /**
         *IMPACT EQUIPE:djeneba - — parcourt toutes les notes et conserves la plus grande;
         * j'ai mis la condition lorsque le tableau est vide ,j'ai mis le code pour prndre l'indice 1 comme la meilleure note
         * j'ai enlevé le -1 qu'il avait ici  for (int i = 1; i < notes.length -1 ; i++)  et la for (int i = 1 c'était i=0
         */

    public static double meilleureNote(double[] notes) {
        if (notes.length==0){
            return 0;
        }
        double meilleure = notes[0] ;
        for (int i = 1; i < notes.length ; i++) {
            if (notes[i] > meilleure) {
                meilleure = notes[i];
            }
        }
        return meilleure;
    }

    /**
     * Nombre de notes supérieures ou égales au seuil.
     * À COMPLÉTER.
     */
    /**
     *IMPACT EQUIPE:djeneba - — comptes les notes qui atteingne ou dépassent le seuil
     * j'ai fais tout le code
     */

    public static int nombreAdmis(double[] notes, double seuil) {
        int compteur = 0;
        for(int i =0; i< notes.length ; i++) {
            if (notes[i]>=seuil){
                compteur++;
            }
        }
        return compteur;
    }

    /**
     * Nombre de notes comprises entre min et max (bornes incluses).
     * À COMPLÉTER.
     */
    /**
     *IMPACT EQUIPE:djeneba - — Vérifie la mention la plus élévée et la plus basse
     * j'ai fais tout le code
     */

    public static int nombreDeNotesEntre(double[] notes, double min, double max) {
        int compteur = 0;
        for(int i =0; i< notes.length ; i++) {
            if (notes[i]>=min && notes[i]<=max){
                compteur++;
            }
        }
        return compteur;

    }

    /**
     * Moyenne avec un bonus de 2 points pour tout le monde (ajoutée par Kevin, « pour faire plaisir au jury »).
     */
    /** j'ai supprimé parceque elle modifie artificiellement les résultats des étudiants
     *
     *
     *
     * Mention du jury : « Très bien » (16 et plus), « Bien » (14 et plus), « Assez bien » (12 et plus),
     * « Passable » (10 et plus), sinon « Ajourné ».
     */
    /**
     *IMPACT EQUIPE:djeneba - — le bon ordre des différentes mentions
     * j'ai changer la disposition de l'ordre
     */


    public static String mention(double moyenne) {
        if (moyenne >= 16) {
            return "Très bien";
        }

        if (moyenne >= 14) {
            return "Bien";
        }
        if (moyenne >= 12) {
            return "Assez bien";
        }


        if (moyenne >= 10) {
            return "Passable";
        }


        return "Ajourné";
    }
}
