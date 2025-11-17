package fr.diginamic.combat.creature;

import java.util.Random;

public class Loup extends creature
{
    public void creerCreature()
    {
        Random alaatoire = new Random();
        this.nom = "Loup";
        this.force = alaatoire.nextInt(9 - 3) + 3;
        this.HP = alaatoire.nextInt(10 - 5) + 5;
    }
}
