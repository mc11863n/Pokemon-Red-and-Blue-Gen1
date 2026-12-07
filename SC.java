import java.util.Random;
import java.util.Scanner;
public class SC {
    static class Catching{
        String Pokemon;
        Random perRandom;

        public Catching(String Pokemon, Random perRandom){
            this.Pokemon = Pokemon;
            this.perRandom = new Random();
        }

        public String getPokemon(){
            return Pokemon;
        }

        public Random getperRandom(){
            return perRandom;
        }

    }

    static class Switching {
        String Pokemon;
        String switching;
        public Switching (String Pokemon, String switching){
            this.Pokemon = Pokemon;
            this.switching = switching;

        }
        
    }
    public static void main(String[] args) {
        Random percentage = new Random();
        Scanner sc = new Scanner(System.in);
        Catching catchAttempt = new Catching("Nidoran", percentage);
        Switching switchPokemon = new Switching(null, null);
        boolean running  = true;

        

        while(running){
            System.out.println("What pokemon would you like to switch with : ");
            System.out.println("1."); //to be added later
            System.out.println("2."); //to be added later
            System.out.println("3."); //to be added later
            System.out.println("4."); //to be added later
            System.out.println("5."); //to be added later
        

            if(!sc.hasNextInt()){
                System.out.println("");
                sc.next();
                continue;
            }
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:

                case 2:

                case 3:

                case 4:

                case 5:
                running = false;
                System.out.println("Exiting out of switching system.....");
                default:
                    System.out.println("Invalid ");
            }
        }
        sc.close();

        if (switchPokemon.switching != null) {
            System.out.println("Switching between " + catchAttempt.getPokemon() + " and " + switchPokemon.switching); //adding the rest later

        }
    

        if (catchAttempt.getPokemon().equals("Nidoran")) {
            System.out.println("Caught " + catchAttempt.getPokemon());
        } else {
            System.out.println("The Pokemon was not caught");
        }

    }
     


}
///for(){}
/// if(){}
/// while(){}
/// else{}