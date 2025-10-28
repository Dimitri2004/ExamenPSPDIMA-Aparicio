import java.util.Arrays;

public class Pares {
    private int totalPares2;
    private int totalPares4;
    private int totalPares6;
    private int totalPares8;
    public synchronized void contadorPares(String cadena){
        char[] digito = cadena.toCharArray();

        cadena= Arrays.toString(digito);
        String[] pares=cadena.split(cadena);
        String t=pares.toString();
            switch (t) {
                case "2":
                    totalPares2 +=1;
                    System.out.println("Digito " + Arrays.toString(digito) + " cantidad " + totalPares2);
                    break;
                case "4":
                    totalPares4 +=1;
                    System.out.println("Digito " + Arrays.toString(digito) + " cantidad " + totalPares4);
                    break;
                case "6":
                    totalPares6 +=1;
                    System.out.println("Digito " + Arrays.toString(digito) + " cantidad " + totalPares6);
                    break;
                case "8":
                    totalPares8 +=1;
                    System.out.println("Digito " + Arrays.toString(digito) + " cantidad " + totalPares8);
                    break;
            }
    }
}
