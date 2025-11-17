package fr.diginamic.combat;

import fr.diginamic.combat.creature.Gobelin;
import fr.diginamic.combat.creature.Loup;
import fr.diginamic.combat.creature.creature;
import fr.diginamic.combat.creature.troll;
import fr.diginamic.combat.inventaire.Inventaire;

import java.util.Random;

public class Jeux
{
    menu Menu;
    Joueur joueur;
    creature[] creature = new creature[3];

    public Jeux()
    {
        this.creature[0] = new Loup();
        this.creature[1] = new Gobelin();
        this.creature[2] = new troll();

        this.Menu = new menu();
        this.joueur = new Joueur();
    }

    public void lancerJeux()
    {
        while (Menu.choix != 5)
        {
            Menu.Menujeu();
            debutCombat(Menu.choix);
            if(joueur.DurerEffet > 0)
            {
                joueur.DurerEffet--;
            }
            else if (joueur.DurerEffet == 0)
            {
                joueur.force -= joueur.inventaire.dernierePotionUtiliser[0];
                joueur.DurerEffet = -1;
                System.out.println("les effet de la potion disparaise");
            }
        }
    }

    public void debutCombat(int reponse)
    {
        switch (reponse)
        {
            case 1:
                joueur.creerPersonnage();
                System.out.println("personnage creer");
                break;
            case 2:
                if(joueur.PeutOnEngagerCombat())
                {
                    int choix = choisirCreature();
                    this.creature[choix].creerCreature();
                    affichageCreature(choix);
                    while (!finCombat(choix))
                    {
                        combat(choix);
                    }
                    if(joueur.HP > 0 && creature[choix].HP <= 0)
                    {
                        chanceLoot();
                        ajouterScore(choix);
                    }

                }
                break;
            case 3:
                Menu.menuPotion();
                int choix = Menu.saisieUtilisateur();
                if(choix == 4)
                {
                    break;
                }
                else
                {
                    joueur.utiliserPotion(choix);
                    break;
                }
            case 4:
                System.out.println("voici votre score :" + joueur.score);
                break;
        }
    }

    public int choisirCreature()
    {
        Random aleatoire = new Random();
        int choix = aleatoire.nextInt(3 - 0) + 0;
        return choix;
    }

    public void affichageCreature(int choix)
    {
        System.out.println("oh non un " + creature[choix].nom + " nous a pris en embuscade");
    }

    public void combat(int choix)
    {
        Random aleatoire = new Random();
        int valeur = aleatoire.nextInt(11 - 1) + 1;
        int DegatJoueur = 0;
        int DegatCreature = 0;
        if((joueur.force + valeur) > (creature[choix].force + valeur))
        {
            DegatJoueur = joueur.attaque(valeur,creature[choix].force);
            creature[choix].reduireHP(DegatJoueur);
            System.out.println("tu as infliger : " + DegatJoueur + " au " + creature[choix].nom);
            System.out.println("HP restant du " + creature[choix].nom + " : " + creature[choix].HP);
        }
        else
        {
            DegatCreature = creature[choix].attaque(valeur,joueur.force);
            joueur.reduireHP(DegatCreature);
            System.err.println("tu as subis : " + DegatCreature);
            System.err.println("tes HP restant : " + joueur.HP);
        }
    }

    public boolean finCombat(int choix )
    {
        if(joueur.HP <= 0 || creature[choix].HP <= 0)
        {
            return true;
        }
        return false;
    }

    public void chanceLoot()
    {
        Random aleatoire = new Random();
        int valeur = aleatoire.nextInt(2 - 0) + 0;
        if(valeur == 1)
        {
            valeur = aleatoire.nextInt(5 - 1) + 1;
            switch (valeur)
            {
                case 1:
                    joueur.inventaire.potion[0].quantiter++;
                    System.out.println("bravo tu as eu une Potion de soin");
                    break;
                case 2:
                    joueur.inventaire.potion[1].quantiter++;
                    System.out.println("bravo tu as eu une Potion d'attaque mineur");
                    break;
                case 3:
                    joueur.inventaire.potion[2].quantiter++;
                    System.out.println("bravo tu as eu une Potion d'attaque majeur");
                    break;
                case 4:
                    joueur.score += 5;
                    System.out.println("bravo tu as eu 5 point de plus dans ton score");
                    break;
            }
        }
        else
        {
            System.out.println("desoler l'ennemi avait aucun ressource");
        }
    }

    public void ajouterScore(int choix)
    {
        switch (creature[choix].nom)
        {
            case "Loup":
                joueur.score++;
                break;
            case "Gobelin":
                joueur.score += 2;
                break;
            case "troll":
                joueur.score += 5;
                break;
        }
    }


}
