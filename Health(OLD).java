/* works with fightingsystem.java & Stats.java; based on level, hp changes. 
includes isFainted boolean, to work for battle */

// class Health {
//     private final int maxHP;
//     private int currentHP;

//     public Health(Stats stats) {
//         // constructors:
//         this.maxHP = stats.getHealth();
//         this.currentHP = maxHP;
//     }

//     // returns dmg dealt:
//     public int takeDamage(int amount) {
//         int before = currentHP;
//         currentHP = Math.min(maxHP, currentHP + Math.max(0, amount));
//         return currentHP - before;
//     }

//     // for fightingsystem.java
//     public boolean isFainted() {
//         return currentHP == 0;
//     }

//     // getters:
//     public int getCurrentHP() 
//     {
//         return currentHP;
//     }

//     public int getMaxHP() 
//     {
//         return maxHP;
//     }

//     @Override
//     public String toString() {
//         return currentHP + "/" + maxHP;
//     }
// }
