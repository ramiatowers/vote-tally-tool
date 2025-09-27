import java.util.List;

public class Metodos {

    public static void mostrarResultado(List<Partido> partidos){
        System.out.println("\nRESULTADOS PARCIALES\n");
        for (Partido p : partidos) {
            String barra = "#".repeat(p.getPorcentaje());
            System.out.printf("%-10s | %3d%% %s%n", p.getNombre(), p.getPorcentaje(), barra);
        }
    }

    public static void limpiarPantalla() {
        System.out.println("\033[H\033[2J");
        System.out.flush();
    }

    public static void aprietaEnter(){
        System.out.println("\nPulsa ENTER para continuar...");
        new java.util.Scanner(System.in).nextLine();
    }
}
