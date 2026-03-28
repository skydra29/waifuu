import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Waifu {
  public static void main(String args[]) {
   Scanner entrada = new Scanner(System.in);
   String opcion;
   
   Set<String> waifus = new HashSet<>();
   waifus.add("kaoruko waguri");
   waifus.add("karane inda");
   waifus.add("ellen joe");
   waifus.add("kurumi tokisaki");
   waifus.add("marin kitagawa");
   waifus.add("mai sakurajima");
   
   

    System.out.println("INGRESA A TU WAIFU (CON APELLIDO)");
    opcion = entrada.nextLine();
    
    if(waifus.contains(opcion.toLowerCase())) {
        System.out.println("Le sabes bro");
    }else{
        System.out.println("no le sabes bro");
    }
    
  }
}