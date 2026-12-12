import java.util.Scanner;

public class Options {

    public static void Option(){

        Scanner sc = new Scanner(System.in);
        
        System.out.println("1. Fight");
        System.out.println("2. Switch Pokemon");
        System.out.println("3. See Stats");
        System.out.print("4. Flee  ");

        if(!sc.hasNextInt()) {
            System.out.println("Please pick 1-4");
            sc.next();
        }

        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            // case 1:
            //     attack();
            //     break;

            case 1:
                switchPokemon();
                break;
        }
            // case 3:
            //     seeStats();
            //     break;

            // case 4:
            //     flee();
            //     break;
    }


        
        
        //this class should let the player pick between 
        // - Fighting (subtracting your current pokemon's attack from the opposing pokemon's health)
        // - Switching (Switching to a new pokemon)
        // - See Stats (view current pokemon's stats)
        // - Flee (end game maybe save current data to a file)

        // public static int fight() { // do after attack method is finished
            // // our current pokemon attacks the enemy pokemon
            // attack(playerPokemon, enemy);
            // if (enemy.getStats().getHealth().isFainted()) return;

            // // enemy's turn to attack our current pokemon
            // attack(enemy, playerPokemon);
        
    

    //private static void attack(Pokemon playerPokemon, Pokemon enemy) {
        // Store.getFirstPokemon();
        // int damage = playerPokemon.getStats().getAttack();
        // int dealt = enemy.getStats().getHealth().takeDamage(damage);

        // System.out.println(playerPokemon.getName() + " dealt " + dealt + " damage to " + enemy.getName() + "!");

        // if (enemy.getStats().getHealth().isFainted()) {
        //     System.out.println(enemy.getName() + " has fainted!");
        // }
    //}

    public static void switchPokemon() {
        Switching.switchPokemon();
        //TODO: implement switching logic, enemy attacks after switching
    }
}

    // public static void seeStats() {
    //     //Stats stats = new Stats();
        
    // }

    // public static void flee() {
        
    // }
