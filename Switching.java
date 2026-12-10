import java.util.Random;
import java.util.Scanner;
public class Switching {
    
    // Pokemon Pokemon;
    // String switching;

    // public Switching(Pokemon Pokemon, String switching){
    //     this.Pokemon = Pokemon;
    //     this.switching = switching;
    // } 

    public void switchPokemon(){
        Scanner in = new Scanner(System.in);
        Pokemon temp = null; 
        while(true){
            System.out.println("Which Pokemon do you want to switch to? (1-6)");
            System.out.println(Store.getStores());
            if(in.hasNextInt()){
                int choice = in.nextInt();
                if(choice == 2){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 3){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 4){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 5){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 6){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }else{
                    System.out.println("Invalid choice. Try again");
                }
            }else{
                System.out.println("Invalid choice. Try again");
                in.next();
        }
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Switch switchPokemon = new Switch(null, null);
        boolean running  = true;

        while(running){
            System.out.println("What pokemon would you like to switch with : ");
            System.out.println("1."); //to be added later
            System.out.println("2."); //to be added later
            System.out.println("3."); //to be added later
            System.out.println("4."); //to be added later
            System.out.println("5."); //to be added later
            System.out.println("6.");
        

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

                case 6:
                running = false;
                System.out.println("Exiting out of switching system.....");
                default:
                    System.out.println("Invalid ");
            }
        }
        sc.close();

        if (switchPokemon.switching != null) {
            System.out.println("Switching between " + "" + " and " + switchPokemon.switching); //adding the rest later

        }
    }

}
///for(){}
/// if(){}
/// while(){}
/// else{}