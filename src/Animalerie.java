import entities.Animal;
import entities.Chat;
import entities.Chien;
import entities.Oiseau;
import utils.CharacterChat;

import java.time.LocalDate;
import java.util.ArrayList;

public class Animalerie {

    private ArrayList<Animal> animaux = new ArrayList<>();

    private void ajouterAnimal(Animal animal){

        animaux.add(animal);


    }


    public static void main(String[] args) {


    Animalerie parcRoyal = new Animalerie();




    Chat minet = new Chat("Minet", 5.2, 30, 'M', 3, CharacterChat.ENERGETIQUE, true, true);
    Chien rex = new Chien("Rex", 17, 70, 'M', 3);
        System.out.println(minet);
        System.out.println(rex);
        for (int i = 0; i < 100 ; i++) {
        System.out.println(rex.estDeceder());
        }

        parcRoyal.ajouterAnimal(minet);
        parcRoyal.ajouterAnimal(rex);


        parcRoyal.animaux.forEach( animal -> System.out.println(animal));
        parcRoyal.animaux.forEach( animal -> animal.estDeceder());
        parcRoyal.animaux.stream().filter(animal -> animal instanceof Oiseau).count();



    }












}
