
import java.util.Arrays;

public class App {
    public static void main(String[] args){
        int[] numeri = {5, 10, 15};
        ListaInteriCiclabile lista = new ListaInteriCiclabile(numeri);

        System.out.println(Arrays.toString(lista.getListaInteriCiclabile()));
        System.out.println(lista.getElementoSuccessivo());
        System.out.println(lista.getElementoSuccessivo());
        System.out.println("Elementi presenti?" + lista.hasAncoraElementi());
        System.out.println(lista.getElementoSuccessivo());
        System.out.println("Elementi presenti?" + lista.hasAncoraElementi());
        System.out.println(lista.getElementoSuccessivo());
    }
}
