package entities;

import utils.CharacterChat;

import java.time.LocalDate;

public class Chat extends Animal{


    private CharacterChat characters;
    private boolean griffeCoupees;
    private boolean longPoil;


    public Chat(String nom, double poids, double taille, char sexe, int age, CharacterChat characters, boolean griffeCoupees, boolean longPoil) {
        super(nom, poids, taille, sexe, age);
        this.characters = characters;
        this.griffeCoupees = griffeCoupees;
        this.longPoil = longPoil;
    }

    @Override
    protected void crier() {

        System.out.println("");

    }

    @Override
    protected int calculerAgeHumain() {

        int agehumain = 0;
        if (age <= 2 ){
            agehumain = age * 12;

        } else if ( age > 2){
            ageHumain = 24 + ((age-2) * 5);

        }
        return ageHumain;
    }

    @Override
    protected double getProbabilite() {
        return 0.5;
    }

    @Override
    public String toString() {
        return "Chat{" +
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
