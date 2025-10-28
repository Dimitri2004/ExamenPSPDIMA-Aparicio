package Ejercicio1;

public class Hilo extends Thread{
    private String name;

    public Hilo(String name){
        super();
        this.name=name;
    }
    @Override
    public void run(){
        for (int i=0;i<8;i++){
            System.out.println(name+" interaccion "+i);
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Interrmpido por "+e.getMessage());
            }
        }
    }
}
