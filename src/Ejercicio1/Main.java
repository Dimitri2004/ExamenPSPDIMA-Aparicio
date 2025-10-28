package Ejercicio1;

public class Main {
    public static void main(String[] args)  {
        Hilo h1=new Hilo("Soy Hilo 1 ");
        Hilo h2=new Hilo("Soy Hilo 2 ");
        Hilo h3=new Hilo("Soy Hilo 3 ");
try {
    h3.start();
    h3.join();
    h2.start();
    h2.join();
    h1.start();
    h1.join();
} catch (InterruptedException e) {
    System.out.println("Error en :"+e.getMessage());
}
    }
}
