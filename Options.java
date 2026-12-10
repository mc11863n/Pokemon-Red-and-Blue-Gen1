import java.util.Scanner;

public class Options {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Do you want to: ");
        System.out.println("Fight (1)");
        System.out.println("Switch Pokemon (2)");
        System.out.println("See Stats (3)");
        System.out.println("Flee (4)");

        if(!sc.hasNextInt()) {
            System.out.println("Please pick 1-4");
            sc.next();
        }

        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1:
                fight();

            case 2:
                switchPokemon();

            case 3:
                seeStats(null);

            case 4:
                flee();
        }

    }
    
    //this class should let the player pick between 
    // - Fighting (subtracting your current pokemon's attack from the opposing pokemon's health)
    // - Switching (Switching to a new pokemon)
    // - See Stats (view current pokemon's stats)
    // - Flee (end game maybe save current data to a file)

    public static int fight() { // do later
        // our current pokemon attacks the enemy pokemon
        // TODO: implement attack method
        if (enemy.getHealth().isFainted()) return;

        // enemy's turn to attack our current pokemon
        // attack method here
        
    }

    private static void attack(Pokemon playerPokemon, Pokemon enemy) {
        // TODO: please fix this and above
        Store.getFirstPokemon();
        int damage = playerPokemon.getAttack();
        int dealt = enemy.getHealth().subtract(damage);
    }

    public static void switchPokemon() {
        Switching.main(new String[]{});
        //TODO: implement switching logic, enemy attacks after switching
    }

    public static void seeStats(Stats stats) {
        //Stats stats = new Stats();
        System.out.println("Level: " + stats.getBaseLevel());
        System.out.println("Health: " + stats.getHealth());
        System.out.println("Attack: " + stats.getAttack());
    }

    public static void flee() {
        
    }
}