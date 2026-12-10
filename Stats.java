import java.util.Random;


class Stats {
    Random rand = new Random();
    int baseLevel, health, attack;

    public Stats(int baseLevel, int health, int attack) {
        this.baseLevel = baseLevel;
        this.health = health;
        this.attack = attack;
    }

    public Stats(int base) {
        baseLevel = base;
        if(baseLevel <= 5){
            health = rand.nextInt(15, 30+1);
            attack = rand.nextInt(5, 10+1);
        } else if(baseLevel <= 10 && baseLevel > 5){
            health = rand.nextInt(30, 55+1);
            attack = rand.nextInt(10, 20+1);
        } else if(baseLevel <= 15 && baseLevel > 10){
            health = rand.nextInt(55, 70+1);
            attack = rand.nextInt(20, 31);
        } else{
            health = rand.nextInt(70, 100+1);
            attack = rand.nextInt(30, 41);
        }
    }

    public int getHealth(){
        return health;
    }

    public int getBaseLevel(){
        return baseLevel;
    }

    public int getAttack(){
        return attack;
    }
}