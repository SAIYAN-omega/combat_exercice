package fr.diginamic.combat.creature;

import java.util.Random;

public class Gobelin extends creature
{
    public void creerCreature()
    {
        Random alaatoire = new Random();
        this.nom = "Gobelin";
        this.force = alaatoire.nextInt(11 - 5) + 5;
        this.HP = alaatoire.nextInt(16 - 10) + 10;
    }
}
