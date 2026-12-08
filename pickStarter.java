import java.util.Scanner;
import java.util.Random;

public class pickStarter {
    Scanner in = new Scanner(System.in);
    Pokemon starterPokemon;

    public pickStarter(String starterPokemon){
        starterPokemon = null; 
    }

    public void intro(){
        System.out.println("test");

        System.out.println("Pick a starter Pokemon! (1-3)");
        System.out.print("1. Charmander" + "\n2. Squirtle" + "\n3. Bulbasaur ");
        int choice = in.nextInt();

        switch(choice){
            case 1: 
                starterPokemon = new Pokemon("Charmander", 5);
                break;
            case 2: 
                starterPokemon = new Pokemon("Squirtle", 5);
                break;
            case 3: 
                starterPokemon = new Pokemon("Bulbasaur", 5);
                break;
            default:
                System.out.println("Invalid choice.");
                break;

        }

        System.out.println("Great choice! You picked " + starterPokemon);
    }
}
