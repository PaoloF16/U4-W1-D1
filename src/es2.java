import java.util.Scanner;

public class es2 {
    public static void main(String[] args){
         /*Esercizio #2
Implementare un metodo main che chiede all'utente di inserire tre stringhe da tastiera e scrive in console la
concatenazione delle stringhe in ordine di inserimento e in ordine di inserimento inverso.*/
        concatena();
    }
    public static void concatena(){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Insert three texts here:");
        String myString1 = myScanner.nextLine();
        String myString2 = myScanner.nextLine();
        String myString3 = myScanner.nextLine();
        System.out.println(myString3 + myString2 + myString1);
        System.out.println(myString1 + myString2 + myString3);



    }
}


