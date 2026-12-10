
/*TODO:
- Evolutions (Only 2 stages), evolve at level 15 to next stage
- Fighting
- Game Loop
- Fleeing (Make it close program((Maybe make it save to file?))
- Catching */

public class main {
    public static void main(String[] args) {
        pickStarter test = new pickStarter(null);
        Store test2 = new Store();
        Switching test3 = new Switching();
        generatePokemon();
        //adds all the pokemon with randomized stats


        // System.out.println(pokedex.getRandomPokemon());
        System.out.println(test2.getStores());
        test2.addPokemon(Pokedex.getRandomPokemon());
        test2.addPokemon(Pokedex.getRandomPokemon());
        test2.addPokemon(Pokedex.getRandomPokemon());
        test2.addPokemon(Pokedex.getRandomPokemon());
       


        test3.switchPokemon();

        System.out.println(test2.getStores());

        // System.out.println(pokedex);
    }

    public static void generatePokemon(){
        Pokedex pokedex = new Pokedex();
        pokedex.addPokemon("Bulbasaur");
        pokedex.addPokemon("Ivysaur");
        pokedex.addPokemon("Venusaur");
        pokedex.addPokemon("Charmander");
        pokedex.addPokemon("Charmeleon");
        pokedex.addPokemon("Charizard");
        pokedex.addPokemon("Squirtle");
        pokedex.addPokemon("Wartortle");
        pokedex.addPokemon("Blastoise");
        pokedex.addPokemon("Caterpie");
        pokedex.addPokemon("Metapod");
        pokedex.addPokemon("Butterfree");
        pokedex.addPokemon("Weedle");
        pokedex.addPokemon("Kakuna");
        pokedex.addPokemon("Beedrill");
        pokedex.addPokemon("Pidgey");
        pokedex.addPokemon("Pidgeotto");
        pokedex.addPokemon("Pidgeot");
        pokedex.addPokemon("Rattata");
        pokedex.addPokemon("Raticate");
        pokedex.addPokemon("Spearow");
        pokedex.addPokemon("Fearow");
        pokedex.addPokemon("Ekans");
        pokedex.addPokemon("Arbok");
        pokedex.addPokemon("Pikachu");
        pokedex.addPokemon("Raichu");
        pokedex.addPokemon("Sandshrew");
        pokedex.addPokemon("Sandslash");
        pokedex.addPokemon("Nidoran Female");
        pokedex.addPokemon("Nidorina");
        pokedex.addPokemon("Nidoqueen");
    }
}
