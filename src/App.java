import java.util.LinkedList;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<String> family = new LinkedList<>();
        family.add("Hector");
        family.add("Sandra");
        family.add("Daniela");

        System.out.println("-------------------------------");
         for(String f :  family){
            System.out.println(f);
        }
        System.out.println("-------------------------------");

        System.out.println("Atendiendo a "+ family.poll());
        family.add("Lucky");
        
        System.out.println("-------------------------------");
        for(String f :  family){
            System.out.println(f);
        }

       



       
    }
}
