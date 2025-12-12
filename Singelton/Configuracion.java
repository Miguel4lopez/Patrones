package Singelton;
public class Configuracion {
    private static Configuracion instancia;

    private Configuracion() {
        System.out.println("Configuración cargada");
    }

    public static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public void mostrarMensaje() {
        System.out.println("Usando la misma configuración");
    }
}

class Main {
    public static void main(String[] args) {
        Configuracion c1 = Configuracion.getInstancia();
        Configuracion c2 = Configuracion.getInstancia();

        c1.mostrarMensaje();
        System.out.println(c1 == c2);
    }
}
