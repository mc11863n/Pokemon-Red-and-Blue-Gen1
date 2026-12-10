import java.util.ArrayList;
public class Store{
    static ArrayList<Pokemon> storedPokemon = new ArrayList<>();

    public static ArrayList<Pokemon> getStores(){
        return storedPokemon;
    }

    public static void addPokemon(Pokemon poke){
        storedPokemon.add(poke);
    }

    public static void getFirstPokemon() {
        System.out.println(storedPokemon.get(0));
    }

    // public void load(Pokemon poke ){
        

    // }
}
