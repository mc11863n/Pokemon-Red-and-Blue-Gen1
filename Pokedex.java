import java.util.ArrayList;
import java.util.Random;
// stores all pokemon
class Pokedex {
    static ArrayList<Pokemon> pokedex;

    public Pokedex() {
        pokedex = new ArrayList<>();

    }

    public static void addPokemon(Pokemon pokemon) {
        pokedex.add(pokemon);
    }

    public static ArrayList<Pokemon> getPokedex() {
        return pokedex;
    }

    public static Pokemon getPokemon(int i){
        return pokedex.get(i);
    }

    public String toString() {
        StringBuilder build = new StringBuilder();

        for (Pokemon i : pokedex) {
            build.append(i);
            build.append("\n");
        }

        return build.toString();
    }

    public static Pokemon generateWildEncounter() {
        Random rand = new Random();
        // int stage = 0;
        Pokemon wildEncounter = getPokemon(rand.nextInt(pokedex.size()));
        System.out.println("A wild " + wildEncounter + " appeared!");
        return wildEncounter;
    }
}