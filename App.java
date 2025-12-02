import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scn = new Scanner(System.in);
        int opcion = 0;
        System.out.println("\nHola, ¿Que tal estas?");
        System.out.println("¿De que quieres hablar?");
        System.out.println("1. Coches");
        System.out.println("2. Videojuegos");
        System.out.println("3. Television\n");
        System.out.print("Introduce una opcion: ");
        opcion = scn.nextInt();
        System.out.println();
        switch (opcion) {
            case 1:
                System.out.println("¿Antonio Lobato?");
                break;
            case 2:
                System.out.println("Albion online es un mmorpg no lineal en el que escribes tu propia ...");
                break;
            case 3:
                System.out.println("Breaking Bad es una buena serie");
                break;
            default:
                System.out.println("No se de ese tema");
                break;
        }
        System.out.println("Adios\n");
        scn.close();
    }
}
