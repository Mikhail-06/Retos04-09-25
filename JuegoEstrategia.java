import java.util.*;

public class JuegoEstrategia {

    static String[] acciones = {"Corres", "Atacas", "Golpean"};

    public static void main(String[] args) {
        int turnos = 3; // número de turnos a explorar
        ArrayList<String> camino = new ArrayList<String>();
        explorar(turnos, camino);
    }

    static void explorar(int turnosRestantes, ArrayList<String> camino) {
        if (turnosRestantes == 0) {
            System.out.println(camino);
            return;
        }

        for (String accion : acciones) {
            camino.add(accion);
            explorar(turnosRestantes - 1, camino);
            camino.remove(camino.size() - 1);
        }
    }
}
