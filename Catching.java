import java.util.Random;
public class Catching {
    static class Catch {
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
    }

    public static void main(String[] args) {
        Store store = new Store();
        //store.load();
        Random percentage = new Random();
        Pokemon wildPoke = getPokemon();
        Catch catchAttempt = new Catch(wildPoke, percentage);
            
        boolean caught = false;
        while(!caught){
            if (catchAttempt.attempt()) {
                System.out.println("Caught pokemon" + catchAttempt.getPokemon());
                store.addPokemon(wildPoke);
                caught = true;
            } else {
                System.out.println("The Pokemon was not caught, good luck next time gang");
            }
        }
    }
}