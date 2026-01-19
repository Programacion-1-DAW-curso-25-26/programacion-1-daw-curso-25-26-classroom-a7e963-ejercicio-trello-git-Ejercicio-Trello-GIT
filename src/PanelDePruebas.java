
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
        Temperatura F = new Temperatura(50,"F");
        F.convertirACelsius();
        System.out.println(F.mostrar());
        Temperatura C = new Temperatura(50,"C");
        C.convertirAFahrenheit();
        System.out.println(C.mostrar());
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
        Mensaje men1 = new Mensaje("Hola mundo Java");

        System.out.println("Texto original: " + men1.mostrar());
        System.out.println("Mayúsculas: " + men1.aMayusculas());
        System.out.println("Minúsculas: " + men1.aMinusculas());
        System.out.println("Número de palabras: " + men1.contarPalabras());
    }

    public static void probarCronometro() {
        // TODO: iniciar, tic, pausar, mostrarTiempo
    }
}