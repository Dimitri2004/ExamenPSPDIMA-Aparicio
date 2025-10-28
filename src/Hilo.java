public class Hilo extends Thread {
    private Pares cadena;
    private String texto;

    public Hilo(Pares cadena,String texto){
        this.texto=texto;
        this.cadena=cadena;
    }

    @Override
    public void run(){
            cadena.contadorPares(texto);
    }
}
