import java.sql.Array;
import java.util.Arrays;

public class es1 {
    public static void main(String[] args){
        /* Esercizio #1
         Implementare i seguenti metodi:
- moltiplica: accetta due interi e ritorna il loro prodotto
- concatena: accetta una stringa e un intero e restituisce una stringa che concatena gli elementi
- inseriscilnArray: accetta un array di stringhe di cinque elementi ed una stringa e restituisca un array di sei
  elementi in cui la stringa passata sia al terzo posto e le stringhe precedentemente in quarta e quinta posizione
  siano rispettivamente in quinta e sesta.

Scrivere un main che invochi in sequenza i tre metodi realizzati*/
        // First Case:
        System.out.println(moltiplica(10,2));
        System.out.println(moltiplica(2,5));
        // Second Case:
        concatena("Hello",2026);
        // Third Case:
        String [] myArray = {"A","B","C","D","E"};
        String myString = "This is my String";
        String [] myFinalArray = new String[6];
        myFinalArray[0] = myArray[0];
        myFinalArray[1] = myArray[1];
        myFinalArray[2] = myString;
        myFinalArray[3] = myArray[2];
        myFinalArray[4] = myArray[3];
        myFinalArray[5] = myArray[4];

        System.out.println(Arrays.toString(myFinalArray));


    }
    public static int moltiplica(int num1, int num2){
        int result = num1 * num2;
        return result;

    }
    public static void concatena(String myString,int myNumber){
        System.out.println(myString + " "+ myNumber);
    }
}
