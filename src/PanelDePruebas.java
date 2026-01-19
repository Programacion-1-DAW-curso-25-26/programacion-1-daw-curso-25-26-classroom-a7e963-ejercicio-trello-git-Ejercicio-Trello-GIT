
public class PanelDePruebas {

    public static void main(String[] args) {

        // TODO: llamar a métodos de prueba
        probarTemperatura();
        probarContador();
        probarMensaje();
        probarCronometro();
    }

    public static void probarTemperatura() {
        // TODO: crear objetos y mostrar resultados
    }

    public static void probarContador() {
       Cronometro c = new Cronometro();
       c.iniciar();
        System.out.println(c.mostrarTiempo()); // devolvera 0
       for (int i=0;i<5;i++)
           c.tic();
       System.out.println(c.mostrarTiempo()); //devolverá 5
       c.pausar();
       c.tic();
       System.out.println(c.mostrarTiempo());  //devolerá 5 porque esta pausadp
       c.reiniciar();
       c.iniciar();
       c.tic();
       System.out.println(c.mostrarTiempo()); //devolverá 1
    }

    public static void probarMensaje() {
        // TODO: probar mayúsculas, minúsculas, contar palabras
    }

    public static void probarCronometro() {
        // TODO: iniciar, tic, pausar, mostrarTiempo
    }
}