package entities;

import java.time.LocalDate;
import java.util.Random;

public abstract class Animal {

    protected String nom;
    protected double poids;
    protected double taille;
    protected char sexe;
    protected int age;
    protected int ageHumain;
    protected LocalDate dateArrivee = LocalDate.now();
    protected boolean vivant = true;
    protected LocalDate dateDeces;

    public Animal(String nom, double poids, double taille, char sexe, int age) {
        this.nom = nom;
        this.poids = poids;
        this.taille = taille;
        this.sexe = sexe;
        this.age = age;
        this.ageHumain = calculerAgeHumain();

    }

    // methodes abstraites

    public boolean estDeceder(){
        Random rnd = new Random();

        double probabilite = rnd.nextDouble() * 100;

        if( probabilite < getProbabilite()){
            vivant = false;

            dateDeces = LocalDate.now();

            return true;
        }
            return false;

    }



    protected abstract void crier();

    protected abstract int calculerAgeHumain();

    protected abstract double getProbabilite();

//    protected abstract boolean estDecedes();


    @Override
    public String toString() {
        return "Animal{" +
                "nom='" + nom + '\'' +
                ", poids=" + poids +
                ", taille=" + taille +
                ", sexe=" + sexe +
                ", age=" + age +
                ", ageHumain=" + ageHumain +
                ", dateArrivee=" + dateArrivee +
                ", vivant=" + vivant +
                '}';
    }
}
