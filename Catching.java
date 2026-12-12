// import java.util.Random;
// public class Catching {
//     static class Catch {
//         Pokemon pokemon;
//         Random perRandom;

//         public Catch(Pokemon pokemon, Random perRandom) {
//             this.pokemon = pokemon;
//             this.perRandom = perRandom;
//         }

//         public Pokemon getPokemon() {
//             return pokemon;
//         }

//         public boolean attempt() {
//             return perRandom.nextInt(100) < 50;
//         }

//         public boolean store(Pokemon poke) {
//             if(attempt()) {
//                 Store.addPokemon(poke);
//                 System.out.println("Pokemon caught!");
//                 return true;
//             }
//             else {
//                 System.out.println("Failed to catch pokemon, skill issue");
//             }

//             return false;
//         }
//     }
// }