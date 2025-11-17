package fr.diginamic.combat;

import fr.diginamic.combat.inventaire.Inventaire;

import java.util.Random;

public class Joueur
{
    int force;
    int HP;
    int score;
    int DurerEffet;
    Inventaire inventaire;

    public Joueur()
    {
        this.inventaire = new Inventaire();
    }

    public void creerPersonnage()
    {
        Random aleatoire = new Random();
        this.force = aleatoire.nextInt(19 - 12) + 12;
        this.HP = aleatoire.nextInt(51 - 20) + 20;
        this.score = 0;
        this.DurerEffet = -1;
    }

    public boolean PeutOnEngagerCombat()
    {
        if(HP <= 0)
        {
            System.out.println("Votre personnage est décédé. Il a obtenu le score de :" + this.score + " points. Veuillez créer un nouveau personnage");
            return false;
        }
        if(force == 0)
        {
            System.out.println("veuiller créer un personnage");
            return false;
        }
        return true;
    }

    public int attaque(int valeur,int forceEnnemi)
    {
        return (force + valeur) - (forceEnnemi + valeur);
    }

    public void reduireHP(int Degat)
    {
        HP -= Degat;
    }

    public void utiliserPotion(int choix)
    {
        if(this.inventaire.dernierePotionUtiliser[0] == 0)
        {
            switch (choix)
            {
                case 1:
                    this.HP += this.inventaire.potion[0].effet;
                    this.inventaire.potion[0].quantiter--;
                    break;
                case 2:
                    this.force += this.inventaire.potion[1].effet;
                    this.DurerEffet = 1;
                    this.inventaire.potion[1].quantiter--;
                    this.inventaire.dernierePotionUtiliser[0] = this.inventaire.potion[1].effet;
                    break;
                case 3 :
                    this.force += this.inventaire.potion[2].effet;
                    this.DurerEffet = 2;
                    this.inventaire.potion[2].quantiter--;
                    this.inventaire.dernierePotionUtiliser[0] = this.inventaire.potion[2].effet;
                    break;
            }
        }
        else
        {
            System.out.println("vous avez deja une potion actif");
        }

    }
}
