package Observer;
import java.util.ArrayList;
import java.util.List;

interface Observador {
    void actualizar(String mensaje);
}

public class Canal {
    private List<Observador> observadores = new ArrayList<>();

    public void suscribir(Observador o) {
        observadores.add(o);
    }

    public void notificar(String mensaje) {
        for (Observador o : observadores) {
            o.actualizar(mensaje);
        }
    }
}

class Usuario implements Observador {
    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println(nombre + " recibió: " + mensaje);
    }
}

class Main {
    public static void main(String[] args) {
        Canal canal = new Canal();

        Usuario u1 = new Usuario("Miguel");
        Usuario u2 = new Usuario("Ana");

        canal.suscribir(u1);
        canal.suscribir(u2);

        canal.notificar("Nuevo video disponible 🎥");
    }
}
