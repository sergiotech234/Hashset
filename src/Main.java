import java.util.HashSet;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        HashSet<Integer> conjunto = new HashSet<>();

        int i = 0;
        while (i < 100) { // repetimos 100 veces
            int numeros = rand.nextInt(999) + 1; // genera un número entre 1 y 49
            conjunto.add(numeros);
            i++;
        }

        for (int numero : conjunto) {
            System.out.println("Estos son los ganadores: " +numero);
        }
    }
}