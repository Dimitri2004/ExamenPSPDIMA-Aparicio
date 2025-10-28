import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Pares p=new Pares();
        System.out.println("Dame un acadena de numeros");
        String cadena=sc.next();

        Hilo h1=new Hilo(p,cadena);
        Hilo h2=new Hilo(p,cadena);
        Hilo h3=new Hilo(p,cadena);
        Hilo h4=new Hilo(p,cadena);



        h1.start();
        h2.start();
        h3.start();
        h4.start();

    }
}
