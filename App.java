import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scn = new Scanner(System.in);
        int opcion = 0;
        System.out.println("\nHola, ¿Que tal estas?");
        System.out.println("¿De que quieres hablar?");
        System.out.println("1. Coches");
        System.out.println("2. Videojuegos");
        System.out.println("3. Peliculas\n");
        System.out.print("Introduce una opcion: ");
        opcion = scn.nextInt();
        scn.close();
    }
}
