package fr.diginamic.combat.inventaire;

public class Inventaire
{
    public Potion[] potion = new Potion[3];
    public int[] dernierePotionUtiliser = new int[1];

    public Inventaire()
    {
        potion[0] = new PotionSanter();
        potion[1] = new PotionDegatMineure();
        potion[2] = new PotionDegatMajeur();

        for (int i = 0; i < potion.length; i++)
        {
            potion[i].creerPotions();
        }
    }
}
