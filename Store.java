import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;

record pokemonData(int level, boolean canEvolve){}
public class Store{
    static ArrayList<Pokemon> storedPokemon = new ArrayList<>(); 
    

    public static ArrayList<Pokemon> getStores(){
        return storedPokemon;
    }

    public static void addPokemon(Pokemon pokemon){
        storedPokemon.add(pokemon);
    }

    public static void getFirstPokemon() {
        System.out.println(storedPokemon.get(0));
    }
}

class Catch extends Store{
    Pokemon pokemon;
    Random perRandom;

    public Catch(Pokemon pokemon, Random perRandom) {
        this.pokemon = pokemon;
        this.perRandom = perRandom;
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    public boolean attempt() {
        return perRandom.nextInt(100) < 50;
    }

    public boolean store(Pokemon poke) {
        if(attempt()) {
            Store.addPokemon(poke);
            System.out.println("Pokemon caught!");
            return true;
        }
        else {
            System.out.println("Failed to catch pokemon, skill issue");
        }

        return false;
    }
}
