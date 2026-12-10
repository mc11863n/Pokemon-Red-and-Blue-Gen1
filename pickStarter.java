import java.util.Scanner;
import java.util.Random;
public class pickStarter {
    Pokemon starterPokemon;

    public pickStarter(Pokemon starterPokemon){
        starterPokemon = starter(); 
    }


    public Pokemon starter(){
        Scanner in = new Scanner(System.in);

        while(true){
            System.out.println("Pick a starter Pokemon! (1-3)");
            System.out.print("1. Charmander" + "\n2. Squirtle" + "\n3. Bulbasaur ");
            if(in.hasNextInt()){
                int choice = in.nextInt();
                if(choice ==1){
                    starterPokemon = new Pokemon("Charmander", 5);
                    Store.addPokemon(starterPokemon);
                    break;
                }else if(choice==2){ 
                    starterPokemon = new Pokemon("Squirtle", 5);
                    Store.addPokemon(starterPokemon);
                    break;
                }else if(choice==3){
                    starterPokemon = new Pokemon("Bulbasaur", 5);
                    Store.addPokemon(starterPokemon);
                    break;
                }else{
                    System.out.println("Invalid choice. Try again");
                }
            }else{
                System.out.println("Invalid choice. Try again");
                in.next();
            }
        }
        System.out.println("Great choice! You picked " + starterPokemon);
        return starterPokemon;
        
    }
}
