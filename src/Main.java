import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // 1- PRINTAR CARACTERES LETRAS MINUSCULAS ------------------------------------------------------------------------------------------------------

        System.out.println("\n--------------------\n1- PRINTAR CARACTERES LETRAS MINUSCULAS\n");
        List<Character> letters = new ArrayList<>();
        for (char letter = 'A'; letter <= 'z'; letter ++) {
            if ((letter >= 'A' && letter <= 'Z') || (letter >= 'a' && letter <= 'z')) {
                letters.add(letter);
            }
        }
        letters.forEach(System.out::println);

        // 2- PRINTAR CARACTER SEGUN NUMERO ------------------------------------------------------------------------------------------------------

        System.out.println("\n--------------------\n2- PRINTAR CARACTER SEGUN NUMERO\n");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Ingresa un número entre 33 y 126 para conocer su valor ASCII, o pulsa 's' para salir");
            String answer = sc.nextLine().trim();
            if (answer.equalsIgnoreCase("s")) {
                System.out.println("\nHasta luego!");
                break;
            }
            try {
                int code = Integer.parseInt(answer);
                if (code < 33 || code > 126){
                    System.out.println("Fuera de rango: 33 a 126... Prueba otra vez...");
                    continue;
                }
                char ch = (char) code; //Casteo int a char
                System.out.println("El valor ASCII del número " + "'" + code + "'" + ", es: " + "'" + ch + "'");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Escribe un número dentro del rango: 33 a 126, o 's' para salir");
            }
        }

        // 3- BARRAS RESULTADOS ELECTORALES ------------------------------------------------------------------------------------------------------

        System.out.println("\n--------------------\n3- BARRA RESULTADOS ELECTORALES\n");

        List<Partido> partidos = new ArrayList<>();
        partidos.add(new Partido("PP"));
        partidos.add(new Partido("PSOE"));
        partidos.add(new Partido("VOX"));
        partidos.add(new Partido("SUMAR"));
        partidos.add(new Partido("FO"));

        while (true) {
            System.out.println("\nIngresa el porcentaje de votos para cada partido (0..100):\n");
            int suma = 0;
            for (Partido p : partidos) {
                while (true) {
                    System.out.print("Porcentaje para " + p.getNombre() + ": ");
                    if (sc.hasNextInt()) {
                        int pct = sc.nextInt();
                        sc.nextLine(); // consume newline
                        if (pct >= 0 && pct <= 100) {
                            p.setPorcentaje(pct);
                            suma += pct;
                            break; // pasa al siguiente partido
                        } else {
                            System.out.println("Debe estar entre 0 y 100. Intenta de nuevo.");
                        }
                    } else {
                        System.out.println("Entrada inválida. Escribe un entero.");
                        sc.nextLine(); // descarta lo no numérico
                    }
                }
            }

            if (suma > 100) {
                System.out.printf("\n⚠️  Aviso: la suma de porcentajes es %d%% (supera 100%%).\n", suma);
            }

            Metodos.limpiarPantalla();
            Metodos.mostrarResultado(partidos);

            System.out.print("\n¿Actualizar resultados (S/N)? ");
            String ans = sc.nextLine().trim();
            char sn = ans.isEmpty() ? 'N' : Character.toUpperCase(ans.charAt(0));
            if (sn != 'S') {
                Metodos.limpiarPantalla();
                System.out.println("Hasta la próxima!");
                break;
            }
        }

    }
}
