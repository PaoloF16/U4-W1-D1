import java.util.Scanner;

public class es3 {
    public static void main(String[] args){
        /*Esercizio #3
Implementare i seguenti metodi

- perimetroRettangolo che accetta la lunghezza decimale dei due lati di un rettangolo e ne calcola il perimetro
- pariDispari che accetta un numero intero e restituisce O se il numero è pari e 1 se è dispari
- perimetroTriangolo che accetta le lunghezze decimali dei lati di un triangolo e ne restituisca l'area (è possibile
usare la formula di Erone)

Scrivere un main che utilizzi in sequenza i tre metodi chiedendo l'input dei dati all'utente*/
        System.out.println("First Example Perimetri:");
        perimetroRettangolo();
        System.out.println("Second Example Pari e Dispari");
        pariDispari();
        perimetroTriangolo();

    }
    public static void perimetroRettangolo(){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Insert the height");
        double heightRectangle = myScanner.nextDouble();
        System.out.println("Insert the width");
        double widthRectangle = myScanner.nextDouble();
        System.out.println((heightRectangle*2)+(widthRectangle*2));
    }
    public static void pariDispari(){
        Scanner myScannerNumbers = new Scanner(System.in);
        System.out.println("Insert a number");
        int myNumber = myScannerNumbers.nextInt();
        if (myNumber % 2 == 0){
            System.out.println("Your number is even :"+ 0);
        }
        else {
            System.out.println("Your numbers is odd:"+ 1);
        }



    }
    public static void perimetroTriangolo(){
        Scanner triangleScanner = new Scanner(System.in);
        System.out.println("Insert the size here:");
        System.out.println("Insert the first size");
        double lato1 = triangleScanner.nextDouble();
        System.out.println("Insert the second size");
        double lato2 = triangleScanner.nextDouble();
        System.out.println("Insert the third size");
        double lato3 = triangleScanner.nextDouble();
        double perimetro1 = lato1 + lato2 + lato3;
        double perimetro = perimetro1 /2;
        double area = Math.sqrt(perimetro * (perimetro - lato1)*(perimetro - lato2)*(perimetro - lato3));
        System.out.println("The area of triangle is:" + area);
    }
}
