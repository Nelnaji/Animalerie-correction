package entities;

public class Oiseau  extends Animal{


    public Oiseau(String nom, double poids, double taille, char sexe, int age) {
        super(nom, poids, taille, sexe, age);
    }

    @Override
    protected void crier() {

    }

    @Override
    protected int calculerAgeHumain() {
        return 0;
    }

    @Override
    protected double getProbabilite() {
        return 3;
    }
}
