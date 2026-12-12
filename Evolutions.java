public class Evolutions {
    int evolutionlevel;
     
    public Evolutions(int evolutionlevel){
        this.evolutionlevel = evolutionlevel;
    }

    public int Evolution(int evolve){
        evolutionlevel = evolve;
        if(evolutionlevel == baseLevel(15)){
            
        } else{
            
        }
        return evolutionlevel;
    }

    public int baseLevel(int level){
        return level;
    }
}
