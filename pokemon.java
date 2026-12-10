import java.util.ArrayList;
import java.util.Random;
//general class for 1 pokemon
public class Pokemon{
   String name;
   Stats stats; 

   public Pokemon(String name, int baseLevel){
        this.name = name;
        stats = new Stats(baseLevel);
   }

   public String toString(){
        return name;
   }
}