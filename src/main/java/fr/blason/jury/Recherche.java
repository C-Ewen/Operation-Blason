package fr.blason.jury;

/**
 * Lot 1 « Le jury » : retrouver un étudiant par son numéro dans un tableau TRIÉ (cours, chapitre 1).
 * Les méthodes renvoient l'indice du numéro trouvé, ou -1 s'il est absent.
 */
public class Recherche {

    /** Recherche simple, case par case (fournie : elle sert de point de comparaison). */
    /**IMPACT EQUIPE:djeneba - — j'ai conserver le code dedépart
     */

    public static int rechercheSimple(int[] numeros, int cible) {
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == cible) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Recherche binaire dans un tableau trié par ordre croissant.
     */

    /**IMPACT EQUIPE:djeneba - — j'ai corrigé la condition de boucle pour examiner également les dernières case possible
            */

    public static int rechercheBinaire(int[] numerosTries, int cible) {
        int bas = 0;
        int haut = numerosTries.length - 1;

        while (bas <= haut) {
            int milieu = (bas + haut) / 2;

            if (numerosTries[milieu] == cible) {
                return milieu;
            }
            if (numerosTries[milieu] < cible) {
                bas = milieu + 1;
            } else {
                haut = milieu - 1;
            }
        }
        return -1;
    }


    /**
     * Recherche « au hasard » : tire des cases au hasard jusqu'à tomber sur la cible (idée de Kevin, « parfois ça
     * va très vite »).
     *  /**IMPACT EQUIPE:djeneba - — j'ai rien changer au code mais le code sert de point de comparaison
     *             */


    public static int rechercheAuHasard(int[] numeros, int cible) {
        for (int essai = 0; essai < 1000; essai++) {
            int indice = (int) (Math.random() * numeros.length);
            if (numeros[indice] == cible) {
                return indice;
            }
        }
        return -1;
    }

    /**
     * Nombre d'essais (de milieux regardés) de la recherche binaire pour trouver la cible, ou pour conclure
     * qu'elle est absente.
     /**IMPACT EQUIPE:djeneba - — j'ai  fait tout le code j'ai examiné chaque milieu pendant la recherche binaire
     */

    public static int nombreEssais(int[] numerosTries, int cible) {
        int bas = 0;

        int haut = numerosTries.length - 1;

        int essais = 0;

        while (bas <= haut) {

            int milieu = bas + (haut - bas) / 2;

            essais++;

            if (numerosTries[milieu] == cible) {

                return essais;

            }

            if (numerosTries[milieu] < cible) {

                bas = milieu + 1;

            } else {

                haut = milieu - 1;

            }

        }

        return essais;

    }

}





