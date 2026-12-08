import java.util.ArrayList;
import java.util.Random;

// stores all pokemon

class Pokedex {
    ArrayList<Pokemon> pokedex;

    public Pokedex() {
        pokedex = new ArrayList<>();
    }

    public void addPokemon(String name) {
        Random rand = new Random();
        int level = rand.nextInt(20) + 1;

        Pokemon pokemon = new Pokemon(name, level);
        pokedex.add(pokemon);
    }

    public ArrayList<Pokemon> getPokedex() {
        return pokedex;
    }

    public String toString() {
        StringBuilder build = new StringBuilder();

        for (Pokemon i : pokedex) {
            build.append(i);
            build.append("\n");
        }

        return build.toString();
    }
}