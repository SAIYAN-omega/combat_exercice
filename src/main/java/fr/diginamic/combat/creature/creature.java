package fr.diginamic.combat.creature;

public abstract class creature
{
    public String nom;
    public int force;
    public int HP;

    public abstract void creerCreature();
    public int attaque(int valeur,int forceEnnemi)
    {
        return (force + valeur) - (forceEnnemi + valeur);
    }

    public void reduireHP(int Degat)
    {
        HP -= Degat;
    }
}
