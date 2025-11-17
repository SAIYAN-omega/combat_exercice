package fr.diginamic.combat;

import java.util.Scanner;

public class menu extends Joueur
{
    int choix;




    public int verifSaisie(int reponse)
    {

        if(reponse < 1 || reponse > 5)
        {
            System.err.printf("\rrreur de saisie retaper: ");
            reponse = saisieUtilisateur();
        }
        return reponse;
    }

    public int saisieUtilisateur()
    {
        Scanner saisie = new Scanner(System.in);
        int reponse = saisie.nextInt();
        reponse = verifSaisie(reponse);
        return reponse;
    }

    public void afficherMenu()
    {
        System.out.println("---------------------Fantasia---------------------");
        System.out.println("1. Créer le personnage");
        System.out.println("2. Combattre une créature");
        System.out.println("3. Prendre une potion");
        System.out.println("4. Afficher score");
        System.out.println("5. Sortir");
        System.out.print("votre choix : ");
    }

    public void Menujeu()
    {
        afficherMenu();
        this.choix = saisieUtilisateur();
    }

    public void menuPotion()
    {
        System.out.println("--------------------Votre Inventaire--------------------");
        System.out.println("Potion de soin : " + inventaire.potion[0].quantiter + "     {restaure : " + inventaire.potion[0].effet + "}");
        System.out.println("Potion d'attaque mineur : " + inventaire.potion[1].quantiter + "    {force : +" + inventaire.potion[1].effet + "}");
        System.out.println("Potion d'attaque Majeur : " + inventaire.potion[2].quantiter + "    {force : +" + inventaire.potion[2].effet + "}");

        System.out.println("1. utiliser Potion de soin");
        System.out.println("2. utiliser Potion d'attaque mineure");
        System.out.println("3. utiliser Potion d'attaque Majeur");
        System.out.println("4. quitter le menu");
        System.out.println("votre choix : ");
    }
}
