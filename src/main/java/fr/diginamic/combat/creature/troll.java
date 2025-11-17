package fr.diginamic.combat.creature;

import java.util.Random;

public class troll extends creature
{
    public void creerCreature()
    {
        Random alaatoire = new Random();
        this.nom = "troll";
        this.force = alaatoire.nextInt(16 - 10) + 10;
        this.HP = alaatoire.nextInt(31 - 20) + 20;
    }
}
