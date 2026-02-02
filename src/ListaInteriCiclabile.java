
public class ListaInteriCiclabile {
    private int[] elencoNumeri;
    private int index = 0;

    public ListaInteriCiclabile(int[] numeri){
        this.elencoNumeri = numeri;
    }

    public int[] getListaInteriCiclabile() {
        return elencoNumeri;
    }

    public void setListaInteriCiclabile(int[] elencoNumeri) {
        this.elencoNumeri = elencoNumeri;
    }

    public int getIndex() {
        return index;
    }

    private void setIndex(int index) {
        this.index = index;
    }

    public int getElementoSuccessivo(){
        if (!hasAncoraElementi()){
            System.out.println("Questo è l'ultimo elemento dell'array");
            return elencoNumeri[index-1];
        } else {
        int valore =  elencoNumeri[index];
            index++;
        return valore;
        }
    }

    public  boolean hasAncoraElementi(){
        boolean hasAncoraElementi = true;
        if (index > getListaInteriCiclabile().length-1){
            hasAncoraElementi = false;
        }
        return  hasAncoraElementi;
    }
}