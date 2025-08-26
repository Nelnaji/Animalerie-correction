package entities;

public class Chien extends Animal{


    public Chien(String nom, double poids, double taille, char sexe, int age) {
        super(nom, poids, taille, sexe, age);
    }

    @Override
    protected void crier() {

    }

    @Override
    protected double getProbabilite() {
        return 1;
    }


    @Override
    protected int calculerAgeHumain() {
        return age * 7;
    }
}
