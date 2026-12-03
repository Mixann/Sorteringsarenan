import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Arena {                                                // Arena, som kör tävlingen

    public static void main(String[] args) {                        // här startar programmet
        List<Integer> list = randomList(10);                   // skapar en lista med 10 slumptal
        System.out.println(list);                                   // visar listan för att testa
    }

    private static List<Integer> randomList(int size) {             // skapar en lista med "size" slumptal
        Random random = new Random();                               // en slumpgenerator
        List<Integer> list = new ArrayList<>();                     // en tom lista med heltal
        for (int i = 0; i < size; i++) {                            // körs "size" gånger
            list.add(random.nextInt(100000));                // lägger till ett slumptal mellan 0 och 99 999
        }
        return list;                                                // den färdiga listan
    }
}